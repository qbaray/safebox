package com.safebox.exception;

import java.util.Iterator;

import javax.faces.FacesException;
import javax.faces.context.ExceptionHandler;
import javax.faces.context.ExceptionHandlerWrapper;
import javax.faces.event.ExceptionQueuedEvent;
import javax.faces.event.ExceptionQueuedEventContext;

import com.safebox.services.MessageService;

public class AppExceptionHandler extends ExceptionHandlerWrapper{			
	
	private ExceptionHandler exceptionHandler;
	
	private MessageService messageService;
		
	public AppExceptionHandler(ExceptionHandler exceptionHandler) {
        this.exceptionHandler = exceptionHandler;
        this.messageService = new MessageService();
    }
	
	@Override
    public ExceptionHandler getWrapped() {
        return exceptionHandler;
    }
	
	/**
	 * Trim exception leading line from the actual message
	 * @param message
	 * @return
	 */
	private String cleanExceptionMessage(String message){
		String appExceptionPath = AppException.class.getName();
		String dlgExceptionPath = DlgException.class.getName();
		String exceptionPath = Exception.class.getName();
		if(message!=null){
			if(message.startsWith(appExceptionPath + ":")){
				return message.substring((appExceptionPath + ":").length(), message.length()).trim();
			}else if(message.startsWith(dlgExceptionPath + ":")){
				return message.substring((dlgExceptionPath + ":").length(), message.length()).trim();
			}else if(message.startsWith(exceptionPath + ":")){
				return message.substring((exceptionPath + ":").length(), message.length()).trim();
			}else{
				return message;
			}
		}else{
			return "";
		}		
	}
	
	@Override
	public void handle() throws FacesException {
        final Iterator<ExceptionQueuedEvent> queue = getUnhandledExceptionQueuedEvents().iterator();

        while (queue.hasNext()){
            ExceptionQueuedEvent item = queue.next();
            ExceptionQueuedEventContext exceptionQueuedEventContext = (ExceptionQueuedEventContext)item.getSource();
            
            String appExceptionPath = AppException.class.getName();            
            String dlgExceptionPath = DlgException.class.getName();
            
            String message = exceptionQueuedEventContext.getException().getMessage();
            
            /*Could not determine whether exception is an Application Exception or not by using instanceof. It's always
             * coming as FacesException. Here we need to determine whether this is an Application Exception or not in 
             * order to know what type of message to display*/
            if(message!=null && message.startsWith(appExceptionPath)){
            	throwApplicationException(cleanExceptionMessage(message));
            }else if(message!=null && message.startsWith(dlgExceptionPath)){
            	throwDialogException(cleanExceptionMessage(message));
            }else{
            	throwException(cleanExceptionMessage(message));
            }                       
        }
    }
	
	/**
	 * Throws an unexpected exception
	 * @param message
	 */
	private void throwException(String message){		
		messageService.displayPopupErrorMessage(message);
	}
	
	/**
	 * Throws application controlled errors
	 * @param message
	 */
	private void throwApplicationException(String message){		
		messageService.displayApplicationErrorMessage(message);
	}
	
	/**
	 * Throws application controlled errors
	 * @param message
	 */
	private void throwDialogException(String message){		
		messageService.displayDialogErrorMessage(message);
	}
}
