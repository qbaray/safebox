package com.safebox.exception;

import javax.enterprise.context.RequestScoped;

import org.apache.deltaspike.core.api.exception.control.ExceptionHandler;
import org.apache.deltaspike.core.api.exception.control.Handles;
import org.apache.deltaspike.core.api.exception.control.event.ExceptionEvent;

@RequestScoped
@ExceptionHandler
public class ApplicationExceptionHandler {

	public void handleBusinessException(@Handles ExceptionEvent<RuntimeException> event) {
		if (event.isMarkedHandled()){
			return;
		}
		
		System.out.println("Error: " + event.getException().getMessage());
		event.handled();
	}
	
}
