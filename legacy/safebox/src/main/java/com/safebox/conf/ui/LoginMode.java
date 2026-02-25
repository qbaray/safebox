package com.safebox.conf.ui;

public enum LoginMode {
	USERPASS("USERPASS"),
	PATTERN("PATTERN");
	
	private LoginMode(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
