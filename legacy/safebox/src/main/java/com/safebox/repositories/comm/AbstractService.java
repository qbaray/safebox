package com.safebox.repositories.comm;

import java.io.Serializable;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.sql.DataSource;

import org.apache.commons.lang3.ObjectUtils;

import com.common.audit.AuditField;
import com.common.audit.AuditHandler;
import com.common.audit.annotations.Mapped;
import com.common.audit.enums.AuditTransactionType;
import com.common.service.UtilService;
import com.safebox.annotation.AppResource;
import com.safebox.producers.SessionProducer;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditInsert;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditMaster;
import com.safeboxJpa.safeboxJpa.model.jpa.SequenceId;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Stateless
public abstract class AbstractService<T, U> implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	@Inject	
	protected SessionProducer sessionProducer;	
	
	@Inject
	private UtilService utilService;
	
	@Inject
	protected EntityManager entityManager;
	
	@Inject
	private AuditHandler auditHandler;
	
	@Inject
	@AppResource
	private DataSource datasource;
	
	/**
	 * Mark this element as deleted
	 * @param element
	 */
	public void markDeleted(T element) throws Exception{
		((Deleteable)element).setDeleted(true);
		entityManager.merge(element);
		saveAuditUpdate(element);
	}
	
	/**
	 * Mark this element as not deleted
	 * @param element
	 */	
	public void recover(T element) throws Exception{
		((Deleteable)element).setDeleted(false);
		entityManager.merge(element);
		saveAuditUpdate(element);
	}
	
	/**
	 * Generic method which implements actual data insertion
	 * It cascades up to all super classes
	 * @param element
	 * @throws Exception
	 */
	
	@SuppressWarnings("unchecked")
	public void save(T element) throws Exception{
		if(((AbstractModel<T>) element).getId()==null || ((AbstractModel<T>) element).getId().isEmpty()){
			((AbstractModel<T>) element).setId(generateEntityId(element.getClass()));			
		}							
		
		entityManager.persist(element);	
		entityManager.flush();
		
		saveAuditInsert(element);
	}			
	
	/**
	 * save audit update
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	private void saveAuditUpdate(T element) throws Exception{
		List<AuditField> listAuditField = auditHandler.prepareAuditUpdate(element.getClass(), 
				((AbstractModel<T>) element).getId(), 
				sessionProducer.getUser().getFullName());
		
		for(AuditField field: listAuditField){
			Object oldValue = utilService.getPropertyValue(((AbstractModel<T>) element).getOriginalCopy(), field.getFieldName());
			Object newValue = utilService.getPropertyValue(element, field.getFieldName());
			
			if(ObjectUtils.notEqual(oldValue, newValue)){
				if(!field.getAuditableField().joinColumn().isEmpty()){
					
					if(oldValue!=null){						
						oldValue = utilService.getPropertyValue(oldValue, field.getAuditableField().joinColumn());
					}
					
					if(newValue!=null){
						newValue = utilService.getPropertyValue(newValue, field.getAuditableField().joinColumn());
					}
				  	
				}
				
				if(field.getAuditableField().mappedValues().length>0){
					for(Mapped mapped: field.getAuditableField().mappedValues()){
						if(oldValue!=null && Objects.equals(oldValue.toString(), mapped.key())){
							oldValue = mapped.value();
						}
						
						if(newValue!=null && Objects.equals(newValue.toString(), mapped.key())){
							newValue = mapped.value();
						}
					}
				}
				
				if(field.getAuditableField().protectedField()){
					oldValue = "****";
					newValue = "******";
				}
				
				AuditMaster audit = new AuditMaster();
				audit.setFieldId(field.getFieldId());
				audit.setModifiedBy(field.getUserName());
				audit.setTableName(field.getTableName());
				audit.setFieldName(field.getAuditableField().columnAlias().isEmpty()?field.getFieldName():field.getAuditableField().columnAlias());
				audit.setOldValue(oldValue!=null?oldValue.toString():null);
				audit.setNewValue(newValue!=null?newValue.toString():null);
				audit.setTransactionType(AuditTransactionType.U);
								
				audit.setId(generateEntityId(AuditMaster.class));
				entityManager.persist(audit);	
				entityManager.flush();
			}						
		}
	}
	
	/**
	 * Save audit insert
	 * @param auditField
	 * @throws Exception 
	 */	
	@SuppressWarnings("unchecked")
	private void saveAuditInsert(T element) throws Exception{		
		AuditField auditField = auditHandler.prepareAuditInsert(element.getClass(), 
				((AbstractModel<T>) element).getId(), 
				sessionProducer.getUser().getFullName());
				
		if(auditField!=null){
			AuditInsert auditInsert = new AuditInsert();
			auditInsert.setRecordId(auditField.getFieldId());
			auditInsert.setInsertedBy(auditField.getUserName());
			auditInsert.setTableName(auditField.getTableName());
			
			auditInsert.setId(generateEntityId(AuditInsert.class));
			entityManager.persist(auditInsert);	
			entityManager.flush();
		}
	}
	
	/**
	 * Generate an ID for the specified table
	 * @param tableName
	 * @return
	 * @throws Exception
	 */
	protected String generateEntityId(String tableName) throws Exception{
		Integer entityId = null;		
		
		TypedQuery<SequenceId> query = entityManager.createNamedQuery(SequenceId.QUERY_FIND_BY_TAG_NAME, SequenceId.class);
		query.setParameter(SequenceId.PARAM_TAG_NAME, tableName);
		
		SequenceId sequenceId_Jpa = (SequenceId) getSingleResult(query);
		
		if(sequenceId_Jpa!=null){
			SequenceId seq2 = sequenceId_Jpa.createCopy();
			seq2.setNumPart(seq2.getNumPart() + 1);
			entityManager.merge(seq2);
			entityId = seq2.getNumPart();
		}else{
			entityId = 1;
			SequenceId sequenceId = new SequenceId();			
			sequenceId.setId(tableName);
			sequenceId.setChar1("A");
			sequenceId.setChar2("A");
			sequenceId.setNumPart(entityId);
			entityManager.persist(sequenceId);
		}				
		
		return entityId.toString();
	}
	
	/**
	 * Generate an Id for an Entity
	 * @param entityClass
	 * @return
	 * @throws Exception 
	 */
	protected String generateEntityId(Class<?> entityClass) throws Exception{		
		
		String tableName=utilService.getTableNameFromEntityClass(entityClass);		
		
		return generateEntityId(tableName);		
	}
	
	/**
	 * Get a lost of results
	 * @param query
	 * @return
	 */
	
	@SuppressWarnings("unchecked")
	protected List<T> getResultList(Query query){
		List<T> resultList = query.getResultList();
		
		for(T element: resultList){
			((AbstractModel<T>)element).prepareOriginal();
		}
		
		return resultList;
	}
	
	/**
	 * Get a single result and prepares its original
	 * @param query
	 * @return
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	protected T getSingleResult(Query query) throws Exception{
		T element = null;
		
		try{
			element = (T) query.getSingleResult();
			((AbstractModel<T>)element).prepareOriginal();
		}catch(Exception e){
			if(!(e instanceof NoResultException)){
				throw new Exception(e.getMessage());
			}
		}
		
		return element;
	}	
	
	/**
	 * Generic method to perform Updates
	 * @param oldElement
	 * @param newElement
	 * @throws Exception
	 */
	public void update(T newElement) throws Exception{
		entityManager.merge(newElement);
		entityManager.flush();
		
		saveAuditUpdate(newElement);
	}	
			
	
	/**
	 * Delete an Element
	 * @param element
	 * @throws Exception
	 */	
	public void remove(T element) throws Exception{
		@SuppressWarnings("unchecked")
		T toRemove = (T) entityManager.getReference(utilService.getParametrizedClassType(this.getClass(), 0), getEntityId(element));			
		entityManager.remove(toRemove);	
		entityManager.flush();
	}
	
	@SuppressWarnings("unchecked")
	public U getEntityId(T entity) {		
		return (U) entityManager.getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(entity);
	}

	
	/**Compare to values
	 * 
	 * @param value1
	 * @param value2
	 * @return
	 */
	public boolean equalValues(Object value1, Object value2){
    	return ((value1==null && value2 == null) || (value1!=null && value1.equals(value2)));
    }
	
	/**
	 * Generic method find by ID
	 * @return
	 * @throws Exception 
	 */	
	@SuppressWarnings("unchecked")
	public T findById(U id) throws Exception{
		
		Class<T> clazz = (Class<T>) utilService.getParametrizedClassType(this.getClass(), 0);
		
		return findById(id, clazz);
	}
	
	@SuppressWarnings("unchecked")
	public T findById(U id, Class<?> clazz) throws Exception{			
		
		T obj = (T) entityManager.find(clazz, id);
		if(obj!=null){
			((AbstractModel<T>)obj).prepareOriginal();
		}
		
		return obj;
	}
	
	/**
	 * Prepare for stored procedure call
	 * @param procedureName
	 * @param paramsCount
	 * @return
	 * @throws SQLException
	 */
	protected CallableStatement prepareCall(String procedureName, int paramsCount) throws SQLException{
    	CallableStatement cstm = null;
    	
    	String preparedProc = "{call " + procedureName + "(";
    	
    	for(int i=0;i<paramsCount;i++){
    		preparedProc += "?";
    		if(i<paramsCount-1){
    			preparedProc += ",";
    		}
    	}
    	preparedProc += ")}";
    	
    	cstm = datasource.getConnection().prepareCall(preparedProc);
    	
    	return cstm;
    }
}
