package com.safebox.controllers.app.transdescription;

import java.util.ArrayList;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.TransactionCategoryRepository;
import com.safebox.repositories.TransactionDescriptionRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@RequestScoped
public class TransDescriptionController extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransDescriptionForm transDescriptionForm;
	
	@Inject
	private TransactionDescriptionRepository transactionDescriptionService;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private AuditController auditController;
	
	
	@Inject
	private TransactionCategoryRepository transCategService;
	
	@Inject
	private TransactionDescriptionRepository transDescriptionService;
	
	@Inject
	private EditTransDescController editTransDescController;
	
	@Inject
	private EditTransDescForm editTransDescForm;

	@Override
	public void initializeForm() throws Exception {
		if(transDescriptionForm.isInitialized()){
			return;
		}
		
		transDescriptionForm.setStatusSelection(new OptionSelection<StatusOption, String>());
		transDescriptionForm.getStatusSelection().addOption(StatusOption.CURRENT, StatusOption.CURRENT.getValue());
		transDescriptionForm.getStatusSelection().addOption(StatusOption.DELETED, StatusOption.DELETED.getValue());
		transDescriptionForm.getStatusSelection().setSelectedValue(StatusOption.CURRENT);
		transDescriptionForm.setCategories(new OptionSelection<TransactionCategory, String>());
		
		transDescriptionForm.getCategories().addList(transCategService.findAllNotDeleted(),"category");
		
		if(transDescriptionForm.getCategories().isEmpty()){
			transDescriptionForm.getCategories().setSelectedValue(null);
		}else{
			transDescriptionForm.getCategories().setSelectedElementAt(0);
		}
		
		refresh();
				
		transDescriptionForm.setInitialized(true);
	}
	
	@Override
	public void refresh() throws Exception {
		if(transDescriptionForm.getCategories().getSelectedValue()!=null){
			if(transDescriptionForm.getStatusSelection().getSelectedValue().equals(StatusOption.CURRENT)){
				transDescriptionForm.setAddEnabled(true);
				transDescriptionForm.setListDescriptions(transactionDescriptionService.findAllNotDeleted(transDescriptionForm.getCategories().getSelectedValue()));				
			}else if(transDescriptionForm.getStatusSelection().getSelectedValue().equals(StatusOption.DELETED)){
				transDescriptionForm.setAddEnabled(false);
				transDescriptionForm.setListDescriptions(transactionDescriptionService.findAllDeleted(transDescriptionForm.getCategories().getSelectedValue()));
			}else{
				transDescriptionForm.setAddEnabled(false);
				throw new Exception("Selection Option not found");
			}
		}else{
			transDescriptionForm.setAddEnabled(false);
			transDescriptionForm.setListDescriptions(new ArrayList<TransactionDescription>());
		}
		
		transDescriptionForm.setFilterdDescriptions(transDescriptionForm.getListDescriptions());
	}	

	public void openAudit(int rowIndex) throws Exception{		
		auditController.initializeForm(transDescriptionForm.getFilterdDescriptions().get(rowIndex).getId(), TransactionDescription.class);
		auditController.open();
	}
	
	public void onNew(){		
		prepareEditDialog("New Description");			
		editTransDescController.initializeForm(this, null);
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex){
		prepareEditDialog("Edit Description");	
		editTransDescController.initializeForm(this, transDescriptionForm.getFilterdDescriptions().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		transDescriptionService.markDeleted(transDescriptionForm.getFilterdDescriptions().get(rowIndex));			
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		transDescriptionService.recover(transDescriptionForm.getFilterdDescriptions().get(rowIndex));			
		refresh();
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/transdescription/editdesc.xhtml");
		editTransDescForm.setCategories(transDescriptionForm.getCategories());
	}
}
