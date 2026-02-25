package com.safeboxJpa.safeboxJpa.model.enums;

public enum BillFrequency {
	ONETIME("One Time"),
	WEEKLY("Weekly"),
	BIWEEKLY("Bi-Weekly"),
	MONTHLY("Monthly"),
	TWICE_MONTH("Twice a Month"),
	QUATERLY("Quaterly"),
	YEARLY("Yearly");
	
	private BillFrequency(String value){
		this.value = value;
	}
	
	private String value;

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}	
}
