package com.safebox.conf.ui;

public enum FieldColor {
	DEFAULT("#000"),
	RED("#e02c0c"),
	YELLOW("#e68c13"),
	GRAY("#c0c0c0"),
	DARK_BLUE("#032c47"),
	BLUE("#428acb");
	
	private FieldColor(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
