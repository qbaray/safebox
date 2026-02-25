package com.safebox.model.common;

/**
 * Enumeration containing application required values
 * @author Ray
 *
 */
public enum AppSettingsValues {

	TEMP_DIR_NAME("TEMP");
	
	private AppSettingsValues(String value) {
		this.value = value;
	}
	
	private String value;
	
	public String getValue() {
		return this.value;
	}
}
