package com.safebox.controllers.app.transcategory;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.TransactionCategoryRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Named
@RequestScoped
public class NewTransCategController extends EditDialogController<TransactionCategory, TransCategoryController> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private NewTransCategForm newTransCategForm;
	
	@Inject
	private TransactionCategoryRepository transactionCategoryService;	
	
	@Inject
	private MessageService messageService;
	
	@Override
	public void initializeForm(TransCategoryController parentController, TransactionCategory editCateg) {
		
		newTransCategForm.setParentController(parentController);
		newTransCategForm.setEditModelObj(editCateg);
		
		newTransCategForm.setListInOut(new OptionSelection<InOut, String>());
		
		for(InOut inout: InOut.values()){
			newTransCategForm.getListInOut().addOption(inout, inout.getValue());
		}		
		
		populateEditField();
	}

	@Override
	public void save() throws Exception {
		TransactionCategory newCateg = (TransactionCategory)createModel();
		
		if(newTransCategForm.getEditModelObj()==null){
			transactionCategoryService.save(newCateg);
		}else{
			newCateg.setDeleted(((TransactionCategory)newTransCategForm.getEditModelObj()).isDeleted());				
			transactionCategoryService.update(newCateg);
		}
		
		newTransCategForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(newTransCategForm.getEditModelObj()==null?"Category added successfully":"Category updated successfully");			
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}

	@Override
	public void populateEditField() {
		if(newTransCategForm.getEditModelObj()!=null){
			newTransCategForm.setCategoryName(((TransactionCategory)newTransCategForm.getEditModelObj()).getCategory());	
			newTransCategForm.getListInOut().setSelectedValue(((TransactionCategory)newTransCategForm.getEditModelObj()).getInOut());
			newTransCategForm.setReqTransfAccount(newTransCategForm.getEditModelObj().isReqTransAccount());
		}else{
			newTransCategForm.setCategoryName("");	
			newTransCategForm.getListInOut().setSelectedValue(InOut.BOTH);
			newTransCategForm.setReqTransfAccount(false);
		}
	}

	@Override
	public TransactionCategory createModel() {
		TransactionCategory transactionCategory = (newTransCategForm.getEditModelObj()==null?new TransactionCategory():newTransCategForm.getEditModelObj().createCopy());
		transactionCategory.setCategory(newTransCategForm.getCategoryName());	
		transactionCategory.setUser(sessionProducer.getUser());	
		transactionCategory.setInOut(newTransCategForm.getListInOut().getSelectedValue());
		transactionCategory.setReqTransAccount(newTransCategForm.isReqTransfAccount());
		
		return transactionCategory;
	}		
}
