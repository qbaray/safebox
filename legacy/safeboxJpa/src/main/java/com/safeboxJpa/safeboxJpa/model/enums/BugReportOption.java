package com.safeboxJpa.safeboxJpa.model.enums;

/**
 * Enumeration holding possible options to report a bug <br />
 * - Report Bug
 * - Suggest a Feature
 * @author Ray
 *
 */
public enum BugReportOption {

	BUG ("Report a Bug"),
	MODIFICATION ("Suggest a Feature");
	
	private BugReportOption(String option){
		this.option = option;
	}
	
	private String option;
	
	public String getOption(){
		return this.option;
	}
}
