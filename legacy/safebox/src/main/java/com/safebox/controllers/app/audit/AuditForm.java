package com.safebox.controllers.app.audit;

import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditInsert;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditMaster;

@Named
@ViewScoped
public class AuditForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Audit page
	 */
	private String auditPageUrl;
	
	/**
	 * Id of field to display audit for
	 */
	private String fieldId;
	
	/**
	 * Table to display audit for	 
	 */
	private String tableName;
	/**
	 * Insert info for audit
	 */
	private AuditInsert auditInsert; 
	
	/**
	 * List of audit movements
	 */
	private List<AuditMaster> listAudit;

	/**
	 * @return the auditPageUrl
	 */
	public String getAuditPageUrl() {
		return auditPageUrl;
	}

	/**
	 * @param auditPageUrl the auditPageUrl to set
	 */
	public void setAuditPageUrl(String auditPageUrl) {
		this.auditPageUrl = auditPageUrl;
	}

	/**
	 * @return the fieldId
	 */
	public String getFieldId() {
		return fieldId;
	}

	/**
	 * @param fieldId the fieldId to set
	 */
	public void setFieldId(String fieldId) {
		this.fieldId = fieldId;
	}

	/**
	 * @return the auditInsert
	 */
	public AuditInsert getAuditInsert() {
		return auditInsert;
	}

	/**
	 * @param auditInsert the auditInsert to set
	 */
	public void setAuditInsert(AuditInsert auditInsert) {
		this.auditInsert = auditInsert;
	}

	/**
	 * @return the listAudit
	 */
	public List<AuditMaster> getListAudit() {
		return listAudit;
	}

	/**
	 * @param listAudit the listAudit to set
	 */
	public void setListAudit(List<AuditMaster> listAudit) {
		this.listAudit = listAudit;
	}

	/**
	 * @return the tableName
	 */
	public String getTableName() {
		return tableName;
	}

	/**
	 * @param tableName the tableName to set
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}					
}
