package com.safebox.conf.ui;

public enum DataTableSettings {
	
	STARTROWS("10"),
	ROWSPERPAGETEMPLATE("10,20,40");
	
	private DataTableSettings(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
