package com.safebox.controllers.app.transaction;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.TransactionRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Named
@RequestScoped
public class EditFieldsController extends EditDialogController<Transaction, TransactionController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditFieldsForm editFieldsForm;
	
	@Inject
	private TransactionRepository transactionService;
	
	@Inject
	private MessageService messageService;

	@Override
	public void save() throws Exception {
		Transaction transaction = createModel();
		
		transactionService.update(transaction);			
		
		editFieldsForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage("Transaction Fields updated successfully");		
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}

	@Override
	public void initializeForm(TransactionController parentController, Transaction editModel) {
		
		editFieldsForm.setParentController(parentController);
		editFieldsForm.setEditModelObj(editModel);
		
		populateEditField();
		
	}

	@Override
	public void populateEditField() {
		editFieldsForm.setConfNumber(((Transaction)editFieldsForm.getEditModelObj()).getConfNumber());
		editFieldsForm.setTransNotes(((Transaction)editFieldsForm.getEditModelObj()).getTransNotes());
		editFieldsForm.setReportPlanning(((Transaction)editFieldsForm.getEditModelObj()).isReportPlanning());
		
	}

	@Override
	public Transaction createModel() throws CloneNotSupportedException {
		Transaction transaction = ((Transaction)editFieldsForm.getEditModelObj()).createCopy();
		transaction.setConfNumber(editFieldsForm.getConfNumber());
		transaction.setTransNotes(editFieldsForm.getTransNotes());
		transaction.setReportPlanning(editFieldsForm.isReportPlanning());
		return transaction;
	}

}
