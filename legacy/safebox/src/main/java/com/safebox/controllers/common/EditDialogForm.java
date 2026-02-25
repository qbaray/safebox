package com.safebox.controllers.common;


public abstract class EditDialogForm<T, U> extends PageForm{
	
	private static final long serialVersionUID = 1L;

	/**
	 * Model to edit, if editing
	 */
	protected T editModelObj;
	
	/**
	 * Controller which displays this dialog
	 */
	protected U parentController;


	/**
	 * @return the editModelObj
	 */
	public abstract T getEditModelObj();

	/**
	 * @param editModelObj the editModelObj to set
	 */
	public void setEditModelObj(T editModelObj) {
		this.editModelObj = editModelObj;
	}

	public U getParentController() {
		return parentController;
	}

	public void setParentController(U parentController) {
		this.parentController = parentController;
	}			
}
