package com.safebox.controllers.app.home;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.enums.BugReportOption;
import com.safeboxJpa.safeboxJpa.model.jpa.BugReport;

@Named
@ViewScoped
public class BugReportForm extends EditDialogForm<BugReport, HomeController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Options to choose from
	 */
	private OptionSelection<BugReportOption, String> bugReportOptions;
	
	/**
	 * The Subject
	 */
	private String subject;
	
	/**
	 * The message
	 */
	private String message;

	public OptionSelection<BugReportOption, String> getBugReportOptions() {
		return bugReportOptions;
	}

	public void setBugReportOptions(OptionSelection<BugReportOption, String> bugReportOptions) {
		this.bugReportOptions = bugReportOptions;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public BugReport getEditModelObj() {
		return this.editModelObj;
	}
}
