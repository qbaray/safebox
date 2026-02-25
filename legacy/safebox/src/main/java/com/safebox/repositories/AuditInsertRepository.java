package com.safebox.repositories;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditInsert;

@Stateless
public class AuditInsertRepository extends AbstractService<AuditInsert, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get Audit Insert for the passed record id
	 * @param recordId
	 * @return
	 * @throws Exception
	 */
	public AuditInsert findAuditInsert(String recordId, String tableName) throws Exception{
		TypedQuery<AuditInsert> query = entityManager.createNamedQuery(AuditInsert.QUERY_FIND_BY_TABLE_RECORD_ID, AuditInsert.class);
		query.setParameter(AuditInsert.PARAM_TABLE_NAME, tableName);
		query.setParameter(AuditInsert.PARAM_RECORD_ID, recordId);
		return (AuditInsert) getSingleResult(query);
	}
}
