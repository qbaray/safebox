package com.safebox.controllers.app.billing;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.ToggleEvent;
import org.primefaces.model.Visibility;

import com.common.service.DateTimeService;
import com.common.standard.OptionSelection;
import com.safebox.conf.ui.BillToDate;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.app.billing.autopay.RunAutoPayController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.BillDetailRepository;
import com.safebox.repositories.BillRepository;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@RequestScoped
public class BillController extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private BillForm billForm;
	
	@Inject
	private BillRepository billService;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private EditBillController editBillController;
	
	@Inject
	private AuditController auditController;	
	
	@Inject
	private BillDetailsController billDetailsController;
	
	@Inject
	private BillPayController billPayController;
	
	@Inject
	private BillHistoryController billHistoryController;
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private AppSession appSession;
	
	@Inject
	private BillDetailRepository billDetailService;
	
	@Inject
	private RunAutoPayController runAutoPayController;
	

	@Override
	public void initializeForm() throws Exception {
		if(billForm.isInitialized()){
			return;
		}
		
		billForm.setStatusOptions(new OptionSelection<StatusOption, String>());
		billForm.getStatusOptions().addOption(StatusOption.CURRENT, StatusOption.CURRENT.getValue());
		billForm.getStatusOptions().addOption(StatusOption.DELETED, StatusOption.DELETED.getValue());
		billForm.getStatusOptions().setSelectedValue(StatusOption.CURRENT);
		
		billForm.setDisplayBillToDate(BillToDate.TODATE);
		
		billForm.setToDate(dateTimeService.getLastDateOfMonth().toDate());
		
		refresh();
		
		billForm.setInitialized(true);
	}
	
	@Override
	public void refresh() throws Exception {
		billForm.setClientDate(appSession.getClientDateTime().toDate());
		
		if(billForm.getStatusOptions().getSelectedValue().toString().equals(StatusOption.CURRENT.toString())){
			billForm.setAddEnabled(true);
			if(billForm.getDisplayBillToDate().equals(BillToDate.ALL)){
				billForm.setListBills(billService.findAllNotDeleted());
			}else{
				billForm.setListBills(billService.findAllNotDeletedToDate(billForm.getToDate()));
			}
			
		}else if(billForm.getStatusOptions().getSelectedValue().toString().equals(StatusOption.DELETED.toString())){
			billForm.setAddEnabled(false);
			billForm.setListBills(billService.findAllDeleted());
		}else{
			billForm.setAddEnabled(false);
			throw new Exception("Invalid Status Option");
		}
		
		billForm.setFilteredBills(billForm.getListBills());	
	}	
	public void onNew() throws Exception{
		prepareEditDialog("New Bill");
		editBillController.initializeForm(this,  null);
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex) throws Exception{
		prepareEditDialog("Edit Bill");
		editBillController.initializeForm(this,  billForm.getFilteredBills().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	/**
	 * Display dialog to run auto-payments
	 * @throws Exception 
	 */
	public void onRunAuto() throws Exception {
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("75%");
		mainPageForm.getPageDialog().setHeader("Run Auto Payments");
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/billing/run-auto-pay.xhtml");
		runAutoPayController.initializeForm(this,  null);
		mainPageForm.getPageDialog().open();
	}
	
	public void openAudit(int rowIndex) throws Exception{		
		auditController.initializeForm(billForm.getFilteredBills().get(rowIndex).getId(), Billing.class);
		auditController.open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		billService.markDeleted(billForm.getFilteredBills().get(rowIndex));		
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		billService.recover(billForm.getFilteredBills().get(rowIndex));			
		refresh();
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("45%");
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/billing/editbill.xhtml");
	}	
	
	public void onBillDetail(int rowIndex) throws Exception{
		prepareEditDialog("Bill Details");
		mainPageForm.getPageDialog().setSrc("../../pages/app/billing/billdetails.xhtml");	
		
		billForm.getFilteredBills().get(rowIndex).setListDetails(billDetailService.getBillDetails(billForm.getFilteredBills().get(rowIndex)));
		
		billDetailsController.initializeForm(this, billForm.getFilteredBills().get(rowIndex).getListDetails(), billForm.getFilteredBills().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void onPayBill(int rowIndex) throws Exception{
		prepareEditDialog("Pay " + billForm.getFilteredBills().get(rowIndex).getDescription());
		mainPageForm.getPageDialog().setSrc("../../pages/app/billing/paybill.xhtml");
		billPayController.initializeForm(this,  billForm.getFilteredBills().get(rowIndex));	
		mainPageForm.getPageDialog().open();
	}
	
	public String resolveCellColor(int index) throws Exception{
		String color = billForm.getCellColorTemplate()[0];
		
		if(index < billForm.getFilteredBills().size()){
			if(billForm.getFilteredBills().get(index).getNextDueDate().compareTo(billForm.getClientDate())<=0){
				color = billForm.getCellColorTemplate()[1];
			}
		}
		
		return color;
	}
	
	public void onBillHistory(int rowIndex) throws Exception{
		prepareEditDialog("Bill History");
		mainPageForm.getPageDialog().setWidth("70%");
		mainPageForm.getPageDialog().setSrc("../../pages/app/billing/billhistory.xhtml");	
		billHistoryController.initializeForm(this, billForm.getFilteredBills().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void onRowExpanded(ToggleEvent event) throws Exception{
		if (event.getVisibility() == Visibility.VISIBLE) {
			int billIndex = findBillInList((Billing)event.getData());	
			if(billIndex<0){
				throw new Exception("Bill not found in list to display details");
			}else{
				billForm.getFilteredBills().get(billIndex).
				setListDetails(billDetailService.getBillDetails(billForm.getFilteredBills().get(billIndex)));
			}
		}
	}
	
	/**
	 * Find bill index in list
	 * @param bill
	 * @return
	 */
	private int findBillInList(Billing bill){
		for(int i=0; i<billForm.getFilteredBills().size(); i++){
			if(billForm.getFilteredBills().get(i).equals(bill)){
				return i;
			}
		}
		
		return -1;
	}
	
	/**
	 * Determine whether button Run Automatic Payment should be disabled
	 * @return
	 */
	public boolean isRunAutomaticPaymentsDisabled() {
		return billForm.getDisplayBillToDate().equals(BillToDate.ALL) || !billForm.isAddEnabled();
	}
}
