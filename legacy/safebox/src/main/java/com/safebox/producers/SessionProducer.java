package com.safebox.producers;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.New;
import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;

import com.safebox.annotation.AppResource;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@SessionScoped
public class SessionProducer implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@PostConstruct
	public void init() {		
		this.loggedUser = new User();
	}
	
	private User loggedUser;
	
	private boolean deviceRegistered;		
	
	
	
	/**
	 * @return the currentUser
	 */
	public User getUser() {
		return loggedUser;
	}

	/**
	 * @param currentUser the currentUser to set
	 */
	public void setUser(@New User loggedUser) {
		this.loggedUser = loggedUser;
	}

	@PersistenceContext(unitName = "safeboxJpa")	
	private EntityManager entityManager;	

	/**
	 * @return the entityManager
	 */
	@Produces
	@SessionScoped
	public EntityManager getEntityManager() {
		return entityManager;
	}	
	
	/**
	 * Get the DataSource
	 * @return
	 */	
	@Resource(mappedName = "safeboxResource")	
	private DataSource datasource;
	
	@Produces
	@SessionScoped
	@AppResource
	public DataSource getDataSource(){
		return this.datasource;
	}

	public boolean isDeviceRegistered() {
		return deviceRegistered;
	}

	public void setDeviceRegistered(boolean deviceRegistered) {
		this.deviceRegistered = deviceRegistered;
	}
}
