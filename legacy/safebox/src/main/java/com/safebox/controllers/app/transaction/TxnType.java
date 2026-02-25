package com.safebox.controllers.app.transaction;

public enum TxnType {

	TXN_IN,
	TXN_OUT,
	ADJUST_CREDIT_BALANCE;
	
	public static boolean isTxnIn(final TxnType txnType) {
		return txnType != null && txnType == TXN_IN;
	}
	
	public static boolean isTxnOut(final TxnType txnType) {
		return txnType != null && txnType == TXN_OUT;
	}
	
	public static boolean isAdjustCreditBalance(final TxnType txnType) {
		return txnType != null && txnType == ADJUST_CREDIT_BALANCE;
	}
}
