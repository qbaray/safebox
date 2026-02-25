package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditMaster;

@Stateless
public class AuditRepository extends AbstractService<AuditMaster, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	/**
	 * Get audit for the passed record
	 * @param recordId
	 * @return
	 * @throws Exception
	 */	
	public List<AuditMaster> findAuditByRecordId(String recordId, String tableName) throws Exception{
		TypedQuery<AuditMaster> query = entityManager.createNamedQuery(AuditMaster.QUERY_FIND_BY_TABLE_RECORD_ID, AuditMaster.class);
		query.setParameter(AuditMaster.PARAM_TABLE_NAME, tableName);
		query.setParameter(AuditMaster.PARAM_FIELD_ID, recordId);
		return getResultList(query);	
	}

}
