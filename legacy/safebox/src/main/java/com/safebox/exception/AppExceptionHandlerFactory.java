package com.safebox.exception;

import javax.faces.context.ExceptionHandler;
import javax.faces.context.ExceptionHandlerFactory;

public class AppExceptionHandlerFactory extends ExceptionHandlerFactory{	
	
	public AppExceptionHandlerFactory(ExceptionHandlerFactory exceptionHandlerFactory) {
        this.exceptionHandlerFactory = exceptionHandlerFactory;
    }
	
	private ExceptionHandlerFactory exceptionHandlerFactory;
	
	@Override
    public ExceptionHandler getExceptionHandler() {
        return new AppExceptionHandler(exceptionHandlerFactory.getExceptionHandler());
    }
}
