package com.safebox.controllers.user;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.formatteddata.Passwordx;
import com.safebox.controllers.app.MainPageController;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.exception.AppException;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.UserRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.User;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Named
@RequestScoped
public class ChangePasswordController extends EditDialogController<User, MainPageController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private ChangePasswordForm changePasswordForm;
	
	@Inject
	private UserRepository userService;	        
	
	@Inject
	private SessionProducer sessionProducer;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		if(changePasswordForm.getPassword1().equals(changePasswordForm.getPassword2())){
			User newUser = createModel();
			userService.update(newUser);
			sessionProducer.getUser().setPassword(newUser.getPassword());
			messageService.displayApplicationInfoMessage("Your password has been successfully updated");				
			RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
		}else{
			throw new AppException("Passwords must match");
		}
	}

	@Override
	public void initializeForm(MainPageController parentController,
			User editModel) {
		
		changePasswordForm.setEditModelObj(editModel);
		 populateEditField();
	}

	@Override
	public void populateEditField() {
		changePasswordForm.setPassword1("");
		changePasswordForm.setPassword2("");
	}

	@Override
	public User createModel() throws Exception {
		
		User user = changePasswordForm.getEditModelObj().createCopy();
		user.setPassword(new Passwordx(changePasswordForm.getPassword1()).getPasswordEncrypted());
		
		return user;
	}

}
