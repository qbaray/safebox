package com.safebox.controllers.app.billing;

/**
 * Enumeration containing selection options for Limiting Bill Payments
 * @author Ray
 *
 */
public enum LimitBillPayment {
	AMOUNT_OF_PAYMENTS("Amount of Payment"),
	TERMINATION_DATE("Termination Date");
	
	
	private LimitBillPayment(String value){
		this.value = value;
	}
	
	private String value;

	public String getValue() {
		return value;
	}	
}
