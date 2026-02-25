package com.safebox.controllers.app.transaction;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.AbstractAppDataTable;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;

@Named
@ViewScoped
public class TransactionsDataTable extends AbstractAppDataTable<Transaction>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	

}
