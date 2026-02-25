package com.safebox.controllers.app.transaction;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;

@Named
@ViewScoped
public class EditFieldsForm extends EditDialogForm<Transaction, TransactionController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String confNumber;
	
	private String transNotes;
	
	/**
	 * Flag to determine whether report to planning
	 */
	private boolean reportPlanning;

	/**
	 * @return the confNumber
	 */
	public String getConfNumber() {
		return confNumber;
	}

	/**
	 * @param confNumber the confNumber to set
	 */
	public void setConfNumber(String confNumber) {
		this.confNumber = confNumber;
	}

	/**
	 * @return the transNotes
	 */
	public String getTransNotes() {
		return transNotes;
	}

	/**
	 * @param transNotes the transNotes to set
	 */
	public void setTransNotes(String transNotes) {
		this.transNotes = transNotes;
	}

	public boolean isReportPlanning() {
		return reportPlanning;
	}

	public void setReportPlanning(boolean reportPlanning) {
		this.reportPlanning = reportPlanning;
	}

	@Override
	public Transaction getEditModelObj() {
		return this.editModelObj;
	}	
}
