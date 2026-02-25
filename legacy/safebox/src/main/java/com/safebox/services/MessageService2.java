package com.safebox.services;

import javax.ejb.Stateless;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 * Service to display messages to the user
 * @author Ray
 *
 */
public class MessageService2 {	
	
	//private final static String BUNDLE_PACKAGE = "com.i18n.messages";
	
	/**
	 * Get localized message
	 * @param messageKey
	 * @param params
	 * @return
	 */
	/*private String getLocaleMessage(String messageKey, Object[] params){
		try{
			ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_PACKAGE, FacesContext.getCurrentInstance().getViewRoot().getLocale());		
			String value = bundle.getString(messageKey);
			MessageFormat messageFormat = new MessageFormat(value);		
			return messageFormat.format(params);
		}catch(MissingResourceException e){
			return messageKey;
		}				
	}*/
	
	/**
	 * Display the actual message to the user
	 * @param message
	 * @param serverity
	 */
	private void displayApplicationMessageToUser(String message, FacesMessage.Severity serverity){
		FacesContext.getCurrentInstance().addMessage("appMessages", new FacesMessage(serverity, "", message));
	}
	
	/**
	 * Display the actual message to the user
	 * @param message
	 * @param serverity
	 */
	private void displayDialogMessageToUser(String message, FacesMessage.Severity serverity){
		FacesContext.getCurrentInstance().addMessage("dlgMessages", new FacesMessage(serverity, "", message));
	}
	
	/**
	 * Display an error message to the user
	 * @param message
	 */
	private void displayErrorMessageToUser(String message){
		System.out.println("Error: " + message);
		displayApplicationMessageToUser(message, FacesMessage.SEVERITY_ERROR);
	}
	
	/**
	 * Display an informational message to the user
	 * @param message
	 */
	private void displayInfoMessageToUser(String message){
		System.out.println("Info: " + message);
		displayApplicationMessageToUser(message, FacesMessage.SEVERITY_INFO);
	}
	
	/**
	 * Get the locale message
	 * @param messageKey
	 * @return
	 */
	/*private String getLocaleMessage(String messageKey){	
		try{
			ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_PACKAGE, FacesContext.getCurrentInstance().getViewRoot().getLocale());		
			String value = bundle.getString(messageKey);
			return value;
		}catch(MissingResourceException e){
			return messageKey;
		}				
	}*/
	
	/**
	 * Display an application error message with no parameters
	 * @param message
	 */
	public void displayApplicationErrorMessage(String message){
		String displayMessage = message; //getLocaleMessage(message);		
		displayErrorMessageToUser(displayMessage);
	}
	
	/**
	 * Display a dialog error message with no parameters
	 * @param message
	 */
	public void displayDialogErrorMessage(String message){
		String displayMessage = message; //getLocaleMessage(message);		
		displayErrorMessageToUser(displayMessage);
	}
	
	/**
	 * Display information message with no parameters
	 * @param message
	 */
	public void displayInfoMessage(String message){
		String displayMessage = message; //getLocaleMessage(message);		
		displayInfoMessageToUser(displayMessage);
	}
	
	/**
	 * Display an application error message with parameters
	 * @param message
	 * @param params
	 */
	/*public void displayApplicationErrorMessage(String message, Object ... params){
		String displayMessage = getLocaleMessage(message, params);			
		displayErrorMessageToUser(displayMessage);
	}*/
	
	/**
	 * Display a dialog error message with no parameters
	 * @param message
	 */
	public void displayErrorMessage(String message){
		String displayMessage = message; //getLocaleMessage(message);		
		displayErrorMessageToUser(displayMessage);
	}
	
	/**
	 * Display a dialog error message with parameters
	 * @param message
	 * @param params
	 */
	/*public void displayErrorMessage(String message, Object ... params){
		String displayMessage = getLocaleMessage(message, params);		
		displayErrorMessageToUser(displayMessage);
	}*/
}