package com.safebox.controllers.app.accountType;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.AccountTypeRepository;
import com.safebox.repositories.CategoryAccountTypeRepository;
import com.safebox.repositories.TransactionCategoryRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.CategoryAccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

@Named
@RequestScoped
public class EditAccountTypeController extends EditDialogController<AccountType, AccountTypeController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditAccountTypeForm editAccountTypeForm;
	
	@Inject
	private AccountTypeRepository accountTypeService;
	
	@Inject
	private TransactionCategoryRepository transactionCategoryService;
	
	@Inject
	private CategoryAccountTypeRepository categoryAccountTypeService;	

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		AccountType newAccountType = createModel();
		
		if(editAccountTypeForm.getEditModelObj()==null){
			accountTypeService.save(newAccountType);
		}else{
			newAccountType.setDeleted(((AccountType)editAccountTypeForm.getEditModelObj()).isDeleted());
			newAccountType.setId(editAccountTypeForm.getEditModelObj().getId());
			accountTypeService.update(newAccountType);
			categoryAccountTypeService.deleteAllForAccountTye(newAccountType);
		}
		
		for(CategorySelect categorySelect: editAccountTypeForm.getListCategoriesActive()){
			if(categorySelect.isSelected()){
				categoryAccountTypeService.save(CategoryAccountType.createInstance(categorySelect.getCategory(), newAccountType));
			}
		}
			
		editAccountTypeForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(editAccountTypeForm.getEditModelObj()==null?"Account Type added successfully":"Account Type updated successfully");
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
		
	}
	
	@Override
	public void initializeForm(AccountTypeController parentController,AccountType editModel) throws Exception {
		
		editAccountTypeForm.setParentController(parentController);
		editAccountTypeForm.setEditModelObj(editModel);
		
		editAccountTypeForm.setHasLimitOption(new OptionSelection<String, String>());
		editAccountTypeForm.getHasLimitOption().addOption("Y", "Yes");
		editAccountTypeForm.getHasLimitOption().addOption("N", "No");
		
		populateEditField();
		
	}

	@Override
	public void populateEditField() throws Exception {
		loadActiveCategories();
		if(editAccountTypeForm.getEditModelObj()!=null){
			editAccountTypeForm.setAccountType(editAccountTypeForm.getEditModelObj().getType());
			String selectionKey = (editAccountTypeForm.getEditModelObj().isHasLimit()?"Y":"N");
			editAccountTypeForm.getHasLimitOption().setSelectedValue(selectionKey);
			checkForSelectedActiveCategories();
		}else{
			editAccountTypeForm.setAccountType("");
			editAccountTypeForm.getHasLimitOption().setSelectedValue("N");			
		}		
	}
	
	/**
	 * Check and mark selected categories for this type
	 */
	private void checkForSelectedActiveCategories(){		
		for(CategorySelect categorySelect: editAccountTypeForm.getListCategoriesActive()){
			categorySelect.setSelected(CategoryAccountType.listContainsCategory(
						editAccountTypeForm.getEditModelObj().getListCategories(), 
						categorySelect.getCategory()));
		}
	}
	
	/**
	 * Load all active categories for selection
	 * @throws Exception 
	 */
	private void loadActiveCategories() throws Exception{
		List<TransactionCategory> listCategs = transactionCategoryService.findAllNotDeleted();
		editAccountTypeForm.setListCategoriesActive(new ArrayList<CategorySelect>());
		for(TransactionCategory category: listCategs){
			editAccountTypeForm.getListCategoriesActive().add(new CategorySelect(category, false));			
		}
	}

	@Override
	public AccountType createModel() {
		AccountType accountType = new AccountType();
		accountType.setType(editAccountTypeForm.getAccountType());
		accountType.setUser(sessionProducer.getUser());
		accountType.setHasLimit(editAccountTypeForm.getHasLimitOption().getSelectedValue().toString().equals("Y"));
		return accountType;
	}

}
