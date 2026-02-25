package com.safebox.controllers.user;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.safebox.controllers.app.MainPageController;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.UserRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@RequestScoped
public class ProfileController extends EditDialogController<User, MainPageController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private ProfileForm profileForm;
	
	@Inject
	private UserRepository userService;	        
	
	@Inject
	private SessionProducer sessionProducer;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		User newUser = createModel();			
		userService.update(newUser);			
		sessionProducer.getUser().setFirstName(newUser.getFirstName());	
		sessionProducer.getUser().setLastName(newUser.getLastName());
		sessionProducer.getUser().setEmail(newUser.getEmail());
		sessionProducer.getUser().setUserName(newUser.getUserName());	
		messageService.displayApplicationInfoMessage("Your profile has been successfully updated");			
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}

	@Override
	public void initializeForm(MainPageController parentController,
			User editModel) {
		
		profileForm.setEditModelObj(editModel);
		
		populateEditField();
	}

	@Override
	public void populateEditField() {
		profileForm.setFirstName(((User)profileForm.getEditModelObj()).getFirstName());
		profileForm.setLastName(((User)profileForm.getEditModelObj()).getLastName());
		profileForm.setEmail(((User)profileForm.getEditModelObj()).getEmail());
		profileForm.setUserName(((User)profileForm.getEditModelObj()).getUserName());
	}

	@Override
	public User createModel() throws Exception {		
		User user = profileForm.getEditModelObj().createCopy();
		
		user.setFirstName(profileForm.getFirstName());
		user.setLastName(profileForm.getLastName());
		user.setEmail(profileForm.getEmail());
		user.setUserName(profileForm.getUserName());
		
		return user;
	}	
}
