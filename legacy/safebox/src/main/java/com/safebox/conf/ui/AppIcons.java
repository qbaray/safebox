package com.safebox.conf.ui;

public enum AppIcons {

	NEW("fa fa-file-text-o"),
	REFRESH("fa fa-refresh"),
	EDIT("fa fa-pencil"),
	DELETE("fa fa-trash"),
	AUDIT("fa fa-list"),
	RECOVER("fa fa-repeat"),
	OK("fa fa-check"),
	CANCEL("fa fa-times-circle"),
	DETAILS("fa fa-info"),
	PAYBILL("fa fa-money"),
	SEARCH("fa fa-search"),
	TRANSIN("fa fa-plus-circle"),
	TRANSOUT("fa fa-minus-square"),
	ADJUSTCREDITBALANCE("fa fa-money"),
	HISTORY("fa fa-align-center"),
	BUG("fa fa-bug"),
	FILTER("fa fa-filter"),
	CIRCLE_ARROW_DOWN("fa fa-chevron-circle-down"),
	CYCLE_CLOSING("fa fa-credit-card"),
	RUN_AUTO_PAYMENT("fa fa-magic");
	
	private AppIcons(String icon){
		this.icon = icon;
	}
	
	private String icon;
	
	public String getIcon(){
		return icon;
	}
}
