package com.safebox.model.common;

import com.jsqlbuilder.annotations.AuditableField;

public class AuditField {

	public AuditField(Class<?> fieldClass, 
					  String fieldName, 					
					  String tableName,
					  AuditableField auditableField){
		
		this.fieldClass =fieldClass;
		this.fieldName =fieldName;
		this.auditableField = auditableField;
		this.tableName = tableName;
	}
	
	/**
	 * AuditableField annotation
	 */
	private AuditableField auditableField;		
	
	/**
	 * Table name
	 */
	private String tableName;
	
	/**
	 * This field class name
	 */
	private Class<?> fieldClass;
	
	/**
	 * This field's name
	 */
	private String fieldName;	
	
	/**
	 * Record Id
	 */
	private String fieldId;
	
	/**
	 * User name who is making this insertion or update
	 */
	private String userName;

	public Class<?> getFieldClass() {
		return fieldClass;
	}

	public void setFieldClass(Class<?> fieldClass) {
		this.fieldClass = fieldClass;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}	

	public String getFieldId() {
		return fieldId;
	}

	public void setFieldId(String fieldId) {
		this.fieldId = fieldId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public AuditableField getAuditableField() {
		return auditableField;
	}

	public void setAuditableField(AuditableField auditableField) {
		this.auditableField = auditableField;
	}
}
