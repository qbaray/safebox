package com.safebox.services;

import java.io.Serializable;

import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

/**
 * Service to display messages to the user
 * @author Ray
 *
 */
@RequestScoped
@Named
public class MessageService implements Serializable{			
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

//	@Inject
//	private MessageForm messageForm;
	
	private static final String APPMESSAGES = "appMessages";
	private static final String DLGMESSAGES = "dlgMessages";
		
	
	
	/**
	 * Display a pop up error message
	 * @param message
	 */
	public void displayPopupErrorMessage(String message){	
		System.out.println("Error: " + message);
		showPopupDialog(FacesMessage.SEVERITY_ERROR, message);
	}	
	
	/**
	 * Display the pop up message dialog	
	 * @param severity
	 * @param message
	 */
	private void showPopupDialog(Severity severity, String msg){
		final String normalizedText = msg.replace("\n", "<br />");
		/*messageForm.setMessage(new FacesMessage(severity, "Error", normalizedText));		
		RequestContext requestContext = RequestContext.getCurrentInstance(); 
		requestContext.execute("PF('wdgPopupMessageDialog').show();");
		requestContext.update("frmErrorPopupMessage");*/
		FacesMessage message = new FacesMessage(severity, "Error", normalizedText);        
        RequestContext.getCurrentInstance().showMessageInDialog(message);
	}
	
	/**
	 * Display an application error message
	 * @param message
	 */
	public void displayApplicationErrorMessage(String message){	
		System.out.println("Error: " + message);
		FacesContext.getCurrentInstance().addMessage(APPMESSAGES, new FacesMessage(FacesMessage.SEVERITY_ERROR, "", message));
	}
	
	/**
	 * Display a dialog error message
	 * @param message
	 */
	public void displayDialogErrorMessage(String message){	
		System.out.println("Error: " + message);
		FacesContext.getCurrentInstance().addMessage(DLGMESSAGES, new FacesMessage(FacesMessage.SEVERITY_ERROR, "", message));
	}
	
	/**
	 * Display an application error message
	 * @param message
	 */
	public void displayApplicationInfoMessage(String message){	
		System.out.println("Info: " + message);
		FacesContext.getCurrentInstance().addMessage(APPMESSAGES, new FacesMessage(FacesMessage.SEVERITY_INFO, "", message));
	}
	
	/**
	 * Checks whether the specified message is an Informational message
	 *
	 * @return true if message is Informational, otherwise returns false
	 */
	public boolean isInfo(FacesMessage facesMessage) {
		if(facesMessage==null){
			return false;
		}
		return facesMessage.getSeverity() == FacesMessage.SEVERITY_INFO;
	}

	/**
	 * Checks whether the specified message is an Error message
	 *
	 * @return true if message is an Error, otherwise returns false
	 */
	public boolean isError(FacesMessage facesMessage) {
		if(facesMessage==null){
			return false;
		}
		return facesMessage.getSeverity() == FacesMessage.SEVERITY_ERROR;
	}

	/**
	 * Checks whether the specified message is a Warning message
	 *
	 * @return true if message is a Warning, otherwise returns false
	 */
	public boolean isWarn(FacesMessage facesMessage) {
		if(facesMessage==null){
			return false;
		}
		return facesMessage.getSeverity() == FacesMessage.SEVERITY_WARN;
	}
}