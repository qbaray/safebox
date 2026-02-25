package com.safeboxJpa.safeboxJpa.model.enums;

public enum InOut{
	IN("In"),
	OUT("Out"),
	BOTH("Both");
	
	private InOut(String value){
		this.value = value;		
	}
	
	private String value;
		
	public String getValue(){
		return this.value;
	}
}
