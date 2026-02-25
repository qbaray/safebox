package com.safebox.controllers.app.tests;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

@Named
@RequestScoped
public class TestController {

	@Inject
	private TestForm testForm;
	
	public void saveValue(){
		System.out.println(testForm.getInputValue());
	}
}
