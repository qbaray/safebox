package com.safebox.controllers.app.accountgroups;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.AccountGroupRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Named
@RequestScoped
public class NewAccountGroupController extends EditDialogController<AccountGroup, AccountGroupController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private NewAccountGroupForm newAccountGroupForm;
	
	@Inject
	private AccountGroupRepository accountGroupService;
	
	@Inject
	protected SessionProducer sessionProducer;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		AccountGroup accountGroup = createModel();
		
		if(newAccountGroupForm.getEditModelObj()==null){
			accountGroupService.save(accountGroup);
		}else{
				
			accountGroupService.update(accountGroup);
		}
		
		newAccountGroupForm.getParentController().refresh();
		messageService.displayDialogErrorMessage(newAccountGroupForm.getEditModelObj()==null?"Group has been successfully added":"Group has been successfully updated");
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}

	@Override
	public void initializeForm(AccountGroupController parentController,
			AccountGroup editModel) {
		
		newAccountGroupForm.setParentController(parentController);
		newAccountGroupForm.setEditModelObj(editModel);
		
		populateEditField();
	}

	@Override
	public void populateEditField() {
		if(newAccountGroupForm.getEditModelObj()!=null){
			newAccountGroupForm.setGroupName(((AccountGroup)newAccountGroupForm.getEditModelObj()).getGroupName());
		}else{
			newAccountGroupForm.setGroupName("");
		}
	}

	@Override
	public AccountGroup createModel() {
		AccountGroup accountGroup = (newAccountGroupForm.getEditModelObj()==null?new AccountGroup():
									newAccountGroupForm.getEditModelObj().createCopy());
		
		accountGroup.setUser(sessionProducer.getUser());
		accountGroup.setGroupName(newAccountGroupForm.getGroupName());
		
		return accountGroup;
	}

}
