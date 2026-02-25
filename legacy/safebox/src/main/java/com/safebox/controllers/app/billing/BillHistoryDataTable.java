package com.safebox.controllers.app.billing;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.AbstractAppDataTable;
import com.safeboxJpa.safeboxJpa.model.jpa.BillPayHistory;

@Named
@ViewScoped
public class BillHistoryDataTable extends AbstractAppDataTable<BillPayHistory>{
	
	private static final long serialVersionUID = 1L;

}
