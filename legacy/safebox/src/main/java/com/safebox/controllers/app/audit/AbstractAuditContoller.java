package com.safebox.controllers.app.audit;

import com.safebox.controllers.common.PageController;

public abstract class AbstractAuditContoller extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	@Override
	public void initializeForm(){}
	
	public abstract void initializeForm(String fieldId, Class<?> clazz) throws Exception;	

}
