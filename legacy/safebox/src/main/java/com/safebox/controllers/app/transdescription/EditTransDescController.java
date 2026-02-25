package com.safebox.controllers.app.transdescription;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.TransactionDescriptionRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@RequestScoped
public class EditTransDescController extends EditDialogController<TransactionDescription, TransDescriptionController> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditTransDescForm editTransDescForm;	
	
	@Inject
	private TransactionDescriptionRepository transactionDescriptionService;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		TransactionDescription newDesc = (TransactionDescription)createModel();
		
		if(editTransDescForm.getEditModelObj()==null){
			transactionDescriptionService.save(newDesc);
		}else{
			newDesc.setDeleted(((TransactionDescription)editTransDescForm.getEditModelObj()).isDeleted());
			transactionDescriptionService.update(newDesc);
		}
					
		editTransDescForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(editTransDescForm.getEditModelObj()==null?"Description added successfully":"Description updated successfully");			
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
		
	}

	@Override
	public void initializeForm(TransDescriptionController parentController,
			TransactionDescription editModel) {
		
		editTransDescForm.setParentController(parentController);
		editTransDescForm.setEditModelObj(editModel);
		
		editTransDescForm.setListInOut(new OptionSelection<InOut, String>());
		editTransDescForm.getListInOut().addOption(InOut.BOTH, InOut.BOTH.getValue());
		editTransDescForm.getListInOut().addOption(InOut.IN, InOut.IN.getValue());
		editTransDescForm.getListInOut().addOption(InOut.OUT, InOut.OUT.getValue());		
		
		populateEditField();
		
	}

	@Override
	public void populateEditField() {
		if(editTransDescForm.getEditModelObj()!=null){
			editTransDescForm.setDescription(((TransactionDescription)editTransDescForm.getEditModelObj()).getDescription());
			editTransDescForm.getListInOut().setSelectedValue(((TransactionDescription)editTransDescForm.getEditModelObj()).getInOut());
		}else{
			editTransDescForm.setDescription("");
			editTransDescForm.getListInOut().setSelectedValue(InOut.BOTH);
		}
		
	}

	@Override
	public TransactionDescription createModel() {
		TransactionDescription transactionDescription = (editTransDescForm.getEditModelObj()==null?new TransactionDescription():editTransDescForm.getEditModelObj().createCopy());
		transactionDescription.setCategory(editTransDescForm.getCategories().getSelectedValue());		
		transactionDescription.setDescription(editTransDescForm.getDescription());
		transactionDescription.setInOut((InOut) editTransDescForm.getListInOut().getSelectedValue());
		return transactionDescription;
	}

}
