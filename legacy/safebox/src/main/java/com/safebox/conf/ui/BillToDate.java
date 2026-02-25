package com.safebox.conf.ui;

public enum BillToDate {
	ALL("All"),
	TODATE("To Date");
	
	private BillToDate(String value){
		this.value=value;
	}
	
	private String value;

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}		
}
