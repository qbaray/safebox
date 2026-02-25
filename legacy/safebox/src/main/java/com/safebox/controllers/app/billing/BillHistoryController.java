package com.safebox.controllers.app.billing;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.BillPayHistoryRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.BillPayHistory;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Named
@RequestScoped
public class BillHistoryController extends EditDialogController<BillPayHistory, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	@Inject
	private BillPayHistoryRepository billPayHistoryService;
	
	@Inject
	private BillHistoryDataTable billHistoryDataTable;

	@Override
	public void save() {}

	@Override
	public void initializeForm(BillController parentController,
			BillPayHistory editModel) {}
	
	
	public void initializeForm(PageController parentController,Billing bill) throws Exception {
		billHistoryDataTable.setValues(billPayHistoryService.getBillPayHistory(bill));
	}
	
	
	@Override
	public void populateEditField() {}

	@Override
	public BillPayHistory createModel() throws Exception {return null;}
}
