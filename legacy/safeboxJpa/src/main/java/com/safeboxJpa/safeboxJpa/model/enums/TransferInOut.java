package com.safeboxJpa.safeboxJpa.model.enums;

/**
 * Enumeration to track In/Out transfers
 * @author Ray
 *
 */
public enum TransferInOut {
	IN("IN"),
	OUT("OUT");
	
	private TransferInOut(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
