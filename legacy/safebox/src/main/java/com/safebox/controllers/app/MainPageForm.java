package com.safebox.controllers.app;

import javax.annotation.PostConstruct;
import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.PageDialog;
import com.safebox.controllers.common.PageForm;

@Named
@ViewScoped
public class MainPageForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@PostConstruct	
	protected void initForm() {		
		resetDialog();						
	}
	
	public void resetDialog(){
		this.pageDialog = new PageDialog("mainPageDlg", "wdgMainPageDlg");
	}
	
	private final String version = "4.10.3";
	
	/**
	 * Prefix for cookies used to validate pattern login
	 */
	private final String cookiePrefix = "sfbx";
	
	/**
	 * Main Page Dialog
	 */
	private PageDialog pageDialog;
		
	/**
	 * @return the pageDialog
	 */
	public PageDialog getPageDialog() {
		return pageDialog;
	}

	/**
	 * @param pageDialog the pageDialog to set
	 */
	public void setPageDialog(PageDialog pageDialog) {
		this.pageDialog = pageDialog;
	}	

	public String getVersion() {
		return version;
	}

	public String getCookiePrefix() {
		return cookiePrefix;
	}	
}
