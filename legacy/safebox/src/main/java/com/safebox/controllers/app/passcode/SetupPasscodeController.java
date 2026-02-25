package com.safebox.controllers.app.passcode;

import java.util.Map;

import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.safebox.controllers.common.PageController;
import com.safebox.exception.AppException;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.UserRepository;
import com.safebox.services.MessageService;

@Named
@RequestScoped
public class SetupPasscodeController extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private SetupPasscodeForm setupPasscodeForm;

	@Inject
	private UserRepository userService;
	
	@Inject
	private SessionProducer sessionProducer;

	@Inject
	private MessageService messageService;
	
	@Override
	public void refresh() {
		setupPasscodeForm.setPassCode(null);
	}

	@Override
	public void initializeForm() {
		if(setupPasscodeForm.isInitialized()){
			return;
		}
		
		refresh();
		
		setupPasscodeForm.setInitialized(true);
	}

	/**
	 * Invoked when a new pattern is drawn
	 * @throws Exception 
	 */
	public void checkNewPattern() throws Exception{
		FacesContext context = FacesContext.getCurrentInstance();
        Map<String,String> params = context.getExternalContext().getRequestParameterMap();
        String pattern = params.get("newpattern");
        setupPasscodeForm.setPassCode(pattern);
        userService.checkIfPatterALreadyRegistered(pattern);
    	RequestContext.getCurrentInstance().addCallbackParam("resetPattern", false);
	}
	
	public void save() throws Exception{
		if(setupPasscodeForm.getPassCode()==null){
			throw new AppException("Passcode has not been defined");			
		}else{
			sessionProducer.getUser().setPatternLogin(setupPasscodeForm.getPassCode());
			userService.update(sessionProducer.getUser());
			RequestContext.getCurrentInstance().addCallbackParam("resetPattern", true);
			userService.registerDevice();
			messageService.displayApplicationInfoMessage("Passcode has been reset");	
		}
	}
}
