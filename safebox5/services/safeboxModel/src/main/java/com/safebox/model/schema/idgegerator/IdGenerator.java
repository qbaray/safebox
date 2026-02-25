package com.safebox.model.schema.idgegerator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.jsqlbuilder.model.PKIdGenerator;
import com.jsqlbuilder.utils.ModelUtilService;
import com.safebox.model.schema.idgegerator.model.SequenceIdModel;

public class IdGenerator implements PKIdGenerator {

	public static final Object lockTxnObj = new Object();
	
	private final ModelUtilService modelUtilService = ModelUtilService.getInstance();
	
	@Override
	public List<String> generateSequenceId(Class<?> entityClass, int count, Connection connection) throws Exception {		
		synchronized (lockTxnObj) {
			List<SequenceIdModel> listSeqIds = new ArrayList<>();			
			try {
				final String tableName = modelUtilService.getTableNameFromEntityClass(entityClass);
				final String idQualifier = modelUtilService.resolveQualifier(entityClass);
				String sSQL = 
						"SELECT id AS id, char1 AS char1, char2 AS char2, num_part AS numPart, id_qualifier AS idQualifier FROM seq_id WHERE id = ? FOR UPDATE";
				SequenceIdModel seqId;
				try (PreparedStatement stmt = connection.prepareStatement(sSQL)) {
					stmt.setString(1, tableName);
					ResultSet resultSet = stmt.executeQuery();			
					seqId = parseSequenceResultSet(resultSet);									
				}
				
				if(seqId == null) {
					seqId = new SequenceIdModel();
					seqId.setId(tableName);
					seqId.setChar1("A");
					seqId.setChar2("A");
					seqId.setNumPart(count);
					seqId.setIdQualifier(idQualifier);
					insertSequenceId(seqId, connection);
					for(int i=0; i<count; i++) {
						SequenceIdModel lSeqId = seqId.createCopy();
						lSeqId.setNumPart(i + 1);
						listSeqIds.add(lSeqId);
					}			
				}else {			
					for(int i=0; i<count; i++) {
						SequenceIdModel lSeqId = seqId.createCopy();
						lSeqId.setNumPart(seqId.getNumPart() + i + 1);
						listSeqIds.add(lSeqId);
					}
					seqId.setNumPart(seqId.getNumPart() + count);
					updateSequenceId(seqId, connection);
				}		
				if(!connection.getAutoCommit()) {
					connection.commit();
				}
			} catch (Exception e) {				
				if(!connection.getAutoCommit()) {
					connection.rollback();
					connection.close();
				}
				throw e;
			}					
			return listSeqIds.stream().map(s -> parseSequenceIdModel(s)).collect(Collectors.toList());
		}			
	}
	
	private String parseSequenceIdModel(final SequenceIdModel seqId) {
		return seqId.getIdQualifier() + "-" + seqId.getChar1() + seqId.getChar2() + seqId.getNumPart();
	}
	
	private void updateSequenceId(SequenceIdModel seqId, Connection connection) throws SQLException {
		String updateSQL = 
				"UPDATE seq_id" + 
				" SET num_part = ? "
				+ "WHERE id = ?";
		try (PreparedStatement stmt = connection.prepareStatement(updateSQL)) {
			stmt.setInt(1, seqId.getNumPart());
			stmt.setString(2, seqId.getId());
			stmt.executeUpdate();
		}
	}
	
	private void insertSequenceId(SequenceIdModel seqId, Connection connection) throws SQLException {
		String insertSQL = 
				"INSERT INTO seq_id" + 
				" (id,char1,char2,num_part,id_qualifier) VALUES (?,?,?,?,?)";
		try (PreparedStatement stmt = connection.prepareStatement(insertSQL)) {
			stmt.setString(1, seqId.getId());
			stmt.setString(2, seqId.getChar1());
			stmt.setString(3, seqId.getChar2());
			stmt.setInt(4, seqId.getNumPart());
			stmt.setString(5, seqId.getIdQualifier());
			stmt.executeUpdate();			
		}
	}
	
	private SequenceIdModel parseSequenceResultSet(ResultSet resultSet) throws SQLException {		
		SequenceIdModel seqId = null;
		if(resultSet.next()) {
			seqId = new SequenceIdModel();
			seqId.setId(resultSet.getString("id"));
			seqId.setChar1(resultSet.getString("char1"));
			seqId.setChar2(resultSet.getString("char2"));
			seqId.setNumPart(resultSet.getInt("numPart"));
			seqId.setIdQualifier(resultSet.getString("idQualifier"));
		}
		return seqId;
	}

}
