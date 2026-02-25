package com.safebox.conf.ui;

public enum StatusOption {
	CURRENT("Active"),
	DELETED("Inactive");
	
	private StatusOption(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
