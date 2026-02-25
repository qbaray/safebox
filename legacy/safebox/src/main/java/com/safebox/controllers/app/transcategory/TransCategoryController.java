package com.safebox.controllers.app.transcategory;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.TransactionCategoryRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

@Named
@RequestScoped
public class TransCategoryController extends PageController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransCategoryForm transCategoryForm;
	
	@Inject
	private TransactionCategoryRepository transCategService;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private NewTransCategController newTransCategController;
	
	@Inject
	private AuditController auditController;	

	@Override
	public void initializeForm() throws Exception {
		if(transCategoryForm.isInitialized()){
			return;
		}				
		
		transCategoryForm.setSelectOptions(new OptionSelection<StatusOption, String>());		
		transCategoryForm.getSelectOptions().addOption(StatusOption.CURRENT, StatusOption.CURRENT.getValue());
		transCategoryForm.getSelectOptions().addOption(StatusOption.DELETED, StatusOption.DELETED.getValue());
		transCategoryForm.getSelectOptions().setSelectedValue(StatusOption.CURRENT);
		
		refresh();
		
		transCategoryForm.setInitialized(true);
	}	
	
	public void refresh() throws Exception{
		if(transCategoryForm.getSelectOptions().getSelectedValue().equals(StatusOption.CURRENT)){
			transCategoryForm.setAddEnabled(true);
			transCategoryForm.setListTransCategories(transCategService.findAllNotDeleted());
		}else if(transCategoryForm.getSelectOptions().getSelectedValue().equals(StatusOption.DELETED)){
			transCategoryForm.setAddEnabled(false);
			transCategoryForm.setListTransCategories(transCategService.findAllDeleted());
		}else{
			transCategoryForm.setAddEnabled(false);
			throw new Exception("Selection Option not found");
		}
		
		transCategoryForm.setFilteredTransCategories(transCategoryForm.getListTransCategories());
	}
	
	public void onNew(){		
		prepareEditDialog("New Category");	
		newTransCategController.initializeForm(this, null);
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex){
		prepareEditDialog("Edit Category");	
		newTransCategController.initializeForm(this, transCategoryForm.getFilteredTransCategories().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}

	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/transcategories/edittranscategory.xhtml");
	}
	
	public void openAudit(int rowIndex) throws Exception{		
		auditController.initializeForm(transCategoryForm.getFilteredTransCategories().get(rowIndex).getId(), TransactionCategory.class);
		auditController.open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		transCategService.markDeleted(transCategoryForm.getFilteredTransCategories().get(rowIndex));			
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		transCategService.recover(transCategoryForm.getFilteredTransCategories().get(rowIndex));
		refresh();
	}
}
