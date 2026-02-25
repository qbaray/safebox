package com.safebox.controllers.common;

import javax.ejb.Stateless;
import javax.inject.Inject;

import com.safebox.producers.SessionProducer;

@Stateless
public abstract class EditDialogController<T, U> extends PageController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	@Inject
	protected SessionProducer sessionProducer;
	
	/**
	 * Save method
	 * @throws  
	 */
	public abstract void save() throws Exception;
	
	/**
	 * Implementation of Refresh method here because it is not necessary in an Edit dialog controller
	 */
	@Override
	public void refresh(){}
	
	/**
	 * Implementation of initializeForm method here because it is not necessary in an Edit dialog controller
	 */
	@Override
	public void initializeForm(){}
	
	/**
	 * Method to be overridden to initialize the form and set parent controller
	 * @param parentController
	 */
	public abstract void initializeForm(U parentController, T editModel) throws Exception;
	
	/**
	 * Populate field from edit model object
	 */
	public abstract void populateEditField() throws Exception;
	
	/**
	 * Create a model object from form fields values
	 * @return
	 */
	public abstract T createModel() throws Exception;		
}
