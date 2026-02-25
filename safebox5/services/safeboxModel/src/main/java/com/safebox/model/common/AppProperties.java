package com.safebox.model.common;

/**
 * Application properties
 * @author Ray
 *
 */
public enum AppProperties {
	
	SENDGRID_KEY("sendgrid.key");
	
	private AppProperties(String value) {
		this.value = value;
	}
	
	private String value;
	
	/**
	 * Find AppProperty by its value
	 * @param value
	 * @return
	 */
	public static AppProperties fromValue(String value) {
		for(AppProperties p: AppProperties.values()) {
			if(p.value.equals(value)) {
				return p;
			}
		}
		return null;
	}
	
	public String value() {
		return this.value;
	}
}
