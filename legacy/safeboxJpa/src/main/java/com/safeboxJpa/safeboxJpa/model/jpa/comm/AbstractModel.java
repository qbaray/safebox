package com.safeboxJpa.safeboxJpa.model.jpa.comm;

import java.io.Serializable;
import java.util.Random;

import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import org.apache.commons.lang3.SerializationUtils;


/**
 * 
 * @author Rainier Diaz
 *
 * @param <T>
 */
@MappedSuperclass
public abstract class AbstractModel<T> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public AbstractModel(){
		this.hashCode = generateHashCode();
		initialize();
	}
	
	/**
	 * Method to be overridden if any initialization is required every time an entity instance is created
	 */
	protected void initialize(){}
	
	private int generateHashCode()
    {
        int n = new Random().nextInt(1000);        
        return  (int)(System.currentTimeMillis() + n);
    }
	
	@Id	
	protected String id;
	
	/**
	 * Resets this entity ID
	 */
	public void resetId(){
		this.id = null;
	}		
	
	/**
	 * Original copy of this object 
	 */
	@Transient
	private transient T originalCopy;
	
	/**
	 * Hash Code
	 */
	private transient int hashCode;
	
	@SuppressWarnings("unchecked")
	public void prepareOriginal(){
		this.originalCopy = (T) SerializationUtils.deserialize(SerializationUtils.serialize(this));
	}
	
	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}	
	
	@Override
	public boolean equals(final Object other) {			
		if(!(other instanceof AbstractModel)){
			return false;
		}
		return (((AbstractModel<?>)other).getId()!=null && ((AbstractModel<?>)other).getId().equals(this.id));
	}

	@Override
	public int hashCode() {
		return this.hashCode;
	}

	@SuppressWarnings("unchecked")
	public T createCopy(){
		T obj = (T)SerializationUtils.deserialize(SerializationUtils.serialize(this));
		((AbstractModel<T>)obj).prepareOriginal();
		return obj;
	}

	/**
	 * @return the originalCopy
	 */
	public T getOriginalCopy() {
		return originalCopy;
	}		
}
