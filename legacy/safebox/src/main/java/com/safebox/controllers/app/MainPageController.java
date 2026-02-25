package com.safebox.controllers.app;

import java.io.IOException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.joda.time.DateTime;

import com.common.component.SessionViewForm;
import com.common.service.UtilService;
import com.safebox.controllers.common.PageController;
import com.safebox.controllers.user.ChangePasswordController;
import com.safebox.controllers.user.ProfileController;
import com.safebox.controllers.user.UserSettingController;
import com.safebox.controllers.user.UserSettingForm;
import com.safebox.producers.SessionProducer;

@Named
@RequestScoped
public class MainPageController extends PageController{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	protected MainPageForm mainPageForm;
	
	@Inject	
	protected SessionProducer sessionProducer;
	
	@Inject
	private UtilService utilService;
	
	@Inject
	private ProfileController profileController;
	
	@Inject
	private ChangePasswordController changePasswordController;
	
	@Inject
	private UserSettingController userSettingController;
	
	@Inject
	private UserSettingForm userSettingForm;	
		
	public void initController() throws IOException{		
		if(!sessionProducer.getUser().isLoggedIn()){
			utilService.redirectToURL("../../login/userpass.xhtml");
		}
	}
	
	public void logout() throws IOException{
		sessionProducer.setDeviceRegistered(false);
		sessionProducer.getUser().setLoggedIn(false);
		utilService.redirectToURL("../../login/userpass.xhtml");
	}
	
	public void navigateTo(String page) throws IOException{
		if(page.startsWith("OpenDialog")){
			
		}else{
			utilService.redirectToURL(page + ".xhtml");
		}
	}
	
	public String resolveUserFullName(){
		return sessionProducer.getUser().getFirstName() + " " + sessionProducer.getUser().getLastName();
	}

	@Override
	public void initializeForm() {}

	@Override
	public void refresh() {}
	
	public void prepareUpdateProfile(){
		profileController.initializeForm(this, sessionProducer.getUser());
	}
	
	public void prepareChangePassword(){
		changePasswordController.initializeForm(this, sessionProducer.getUser());
	}
	
	public void prepareUserSettings() throws Exception{
		userSettingForm.setXhtmlPath("../../pages/app/user/user-settings.xhtml");	
		userSettingController.initializeForm(this, sessionProducer.getUser());
	}
}
