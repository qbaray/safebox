package com.safebox.controllers.app.billing;

import java.math.BigDecimal;
import java.util.Date;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.joda.time.DateTime;
import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.BillRepository;
import com.safebox.services.MessageService;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@RequestScoped
public class EditBillController extends EditDialogController<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditBillForm editBillForm;
	
	@Inject
	private BillRepository billService;
	
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private AppSession appSession;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		
		if(editBillForm.getAmount()==null || editBillForm.getAmount().doubleValue()<=0){
			messageService.displayApplicationInfoMessage("A valid Bill Amount is required");			
		}else{		
			if(validateDays1_2ForBiWeekly()){
				Billing newBill = (Billing) createModel();
				if(newBill != null){
					if(editBillForm.getEditModelObj()==null){
						billService.save(newBill);
					}else{
						newBill.setDeleted(editBillForm.getEditModelObj().isDeleted());
						billService.update(newBill);
					}
					
					editBillForm.getParentController().refresh();
					messageService.displayApplicationInfoMessage(editBillForm.getEditModelObj()==null?"Bill added successfully":"Bill updated successfully");
					RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
				}
			}
		}
	}

	@Override
	public void initializeForm(BillController parentController, Billing editModel) throws Exception {
		
		editBillForm.setParentController(parentController);
		editBillForm.setEditModelObj(editModel);
		editBillForm.setLinkedToAccounts(new OptionSelection<Account, String>());
		editBillForm.setDefaultPayAccount(new OptionSelection<Account, String>());
		
		editBillForm.getLinkedToAccounts().addList(accountService.findAllNotDeleted(),"name");				
		editBillForm.getDefaultPayAccount().addList(accountService.findAllNotDeleted(),"name");
		
		editBillForm.setBillFrequency(new OptionSelection<BillFrequency, String>());
		for(BillFrequency entry: BillFrequency.values()){
			editBillForm.getBillFrequency().addOption(entry, entry.getValue());
		}
				
		editBillForm.setLimitBillPaymentOptions(new OptionSelection<LimitBillPayment, String>());
		for(LimitBillPayment lbp: LimitBillPayment.values()){
			editBillForm.getLimitBillPaymentOptions().addOption(lbp,  lbp.getValue());
		}	
		
		populateEditField();
		
		checkForLimitBillPaymentsEnabled();
		
		checkLimitPaymentFieldsEnabled();
	}
	
	/**
	 * Check whether Limit Bill Payments
	 * check box should be enabled
	 */
	private void checkForLimitBillPaymentsEnabled(){
		editBillForm.setLimitBillPaymentsEnabled(editBillForm.getBillFrequency().getSelectedValue()!=null &&
				 !editBillForm.getBillFrequency().getSelectedValue().
				 	equals(BillFrequency.ONETIME));
	}

	@Override
	public void populateEditField() throws Exception {
		if(editBillForm.getEditModelObj()!=null){
			editBillForm.getLinkedToAccounts().setSelectedValue(editBillForm.getEditModelObj().getLinkedToAccount());
			editBillForm.setDescription(editBillForm.getEditModelObj().getDescription());
			editBillForm.setAmount(editBillForm.getEditModelObj().getAmount());
			editBillForm.setBalance(editBillForm.getEditModelObj().getBalance());
			editBillForm.setNextDueDate(editBillForm.getEditModelObj().getNextDueDate());
			editBillForm.getBillFrequency().setSelectedValue(editBillForm.getEditModelObj().getFrequency());
			editBillForm.setDay1(editBillForm.getEditModelObj().getDay1());
			editBillForm.setDay2(editBillForm.getEditModelObj().getDay2());
			editBillForm.getDefaultPayAccount().setSelectedValue(editBillForm.getEditModelObj().getDefaultPayAccount());
			
			boolean limitPaymentsSelected = false;			
			
			if(editBillForm.getEditModelObj().getTerminateTotalPayments()!=null){
				editBillForm.getLimitBillPaymentOptions().setSelectedValue(LimitBillPayment.AMOUNT_OF_PAYMENTS);
				editBillForm.setAmountOfPayments(editBillForm.getEditModelObj().getTerminateTotalPayments());
				editBillForm.setCurrentPayments(editBillForm.getEditModelObj().getTerminateCurrentPayments()!=null?editBillForm.getEditModelObj().getTerminateCurrentPayments():0);
				editBillForm.setTerminationDate(editBillForm.getEditModelObj().getTerminateDate());
				limitPaymentsSelected = true;
			}else if(editBillForm.getEditModelObj().getTerminateDate()!=null){
					editBillForm.getLimitBillPaymentOptions().setSelectedValue(LimitBillPayment.TERMINATION_DATE);
					editBillForm.setCurrentPayments(0);
					editBillForm.setTerminationDate(editBillForm.getEditModelObj().getTerminateDate());
					limitPaymentsSelected = true;				
			}else{
				editBillForm.getLimitBillPaymentOptions().setSelectedValue(LimitBillPayment.TERMINATION_DATE);
				editBillForm.setCurrentPayments(0);
			}
			
			editBillForm.setLimitBillPaymentsSelected(limitPaymentsSelected);	
			
			editBillForm.setAutomatic(editBillForm.getEditModelObj().isAutomatic());
		}else{
			editBillForm.getLinkedToAccounts().setSelectedValue(null);
			editBillForm.setDescription("");
			editBillForm.setAmount(new BigDecimal(0));
			editBillForm.setBalance(new BigDecimal(0));
			editBillForm.setNextDueDate(appSession.getClientDateTime().toDate());
			editBillForm.getBillFrequency().setSelectedValue(null);
			editBillForm.setDay1(null);
			editBillForm.setDay2(null);
			editBillForm.getDefaultPayAccount().setSelectedValue(null);
			editBillForm.setLimitBillPaymentsSelected(false);
			editBillForm.getLimitBillPaymentOptions().setSelectedValue(LimitBillPayment.TERMINATION_DATE);
			editBillForm.setCurrentPayments(0);
			editBillForm.setAutomatic(false);
		}		
		
		checkLimitPaymentFieldsEnabled();
	}

	@Override
	public Billing createModel() throws Exception {
		Billing bill = (editBillForm.getEditModelObj()==null?new Billing():editBillForm.getEditModelObj().createCopy());
		
		bill.setLinkedToAccount(editBillForm.getLinkedToAccounts().getSelectedValue());
		bill.setDescription(editBillForm.getDescription());
		bill.setAmount(editBillForm.getAmount());
		bill.setBalance(editBillForm.getBalance());
		bill.setNextDueDate(editBillForm.getNextDueDate());
		if(editBillForm.getBillFrequency().getSelectedValue()!=null){
			BillFrequency selectedFrequency = Enum.valueOf(BillFrequency.class, editBillForm.getBillFrequency().getSelectedValue().toString());
			bill.setFrequency(selectedFrequency);
		}else{	
			bill.setFrequency(null);
		}
		
		bill.setUser(sessionProducer.getUser());
		bill.setDay1(editBillForm.getDay1());
		bill.setDay2(editBillForm.getDay2());
		
		bill.setDefaultPayAccount(editBillForm.getDefaultPayAccount().getSelectedValue());
		
		if(editBillForm.isLimitBillPaymentsEnabled() && editBillForm.isLimitBillPaymentsSelected()){
			if(editBillForm.getLimitBillPaymentOptions().getSelectedValue().equals(LimitBillPayment.TERMINATION_DATE)){
				bill.setTerminateTotalPayments(null);
				bill.setTerminateCurrentPayments(null);
				bill.setTerminateDate(editBillForm.getTerminationDate());
			}else if(editBillForm.getLimitBillPaymentOptions().getSelectedValue().equals(LimitBillPayment.AMOUNT_OF_PAYMENTS)){
				
				bill.setTerminateTotalPayments(editBillForm.getAmountOfPayments());
				try{
					bill.setTerminateDate(calculateTerminationDate(bill));
				}catch(Exception e){
					bill = null;
					throw e;
				}
			}else{
				bill = null;
				messageService.displayApplicationErrorMessage("Termination Bill Payment seleceted option not determined");
			}
			
			if(bill!=null){
				if(bill.getTerminateDate().compareTo(bill.getNextDueDate())<=0){
					bill = null;
					messageService.displayApplicationErrorMessage("Termination Date must be greater than Next Due Date");					
				}
			}
			
		}else{
			bill.setTerminateDate(null);
			bill.setTerminateTotalPayments(null);
			bill.setTerminateCurrentPayments(null);
		}		
		
		bill.setAutomatic(editBillForm.isAutomatic());
		
		return bill;
	}
	
	/**
	 * Calculate Bill Termination Date based on amount of payments
	 * @param dueDate
	 * @param amntPayments
	 * @return
	 * @throws Exception 
	 */
	private Date calculateTerminationDate(Billing bill) throws Exception{		
		DateTime terminationDate = new DateTime(bill.getNextDueDate());
		
		Integer totalPayments = bill.getTerminateTotalPayments() - (bill.getTerminateCurrentPayments()!=null?bill.getTerminateCurrentPayments():0);
		
		for(int i=0; i < totalPayments; i++){
			Billing auxBill = bill.createCopy();
			terminationDate = billService.calculateNextDueDate(auxBill);
			auxBill.setNextDueDate(terminationDate.toDate());
			bill = auxBill;
		}
		
		return terminationDate.toDate();
	}
	
	public void calculateDays12() throws Exception{
		if(editBillForm.getBillFrequency().getSelectedValue()!=null && 
				editBillForm.getBillFrequency().getSelectedValue().toString().equals(BillFrequency.TWICE_MONTH.toString())){
			if(editBillForm.getNextDueDate()==null){
				editBillForm.setNextDueDate(appSession.getClientDateTime().toDate());
			}
			DateTime dateSet = new DateTime(editBillForm.getNextDueDate());				
			editBillForm.setDay1(dateSet.getDayOfMonth());
			dateSet = dateSet.plusDays(15);
			editBillForm.setDay2(dateSet.getDayOfMonth());
		}else{
			editBillForm.setDay1(null);
			editBillForm.setDay2(null);
		}
		
		checkForLimitBillPaymentsEnabled();
		
		onAmountOfPaymentsChange();
	}

	private boolean validateDays1_2ForBiWeekly() throws Exception{
		boolean valOk = true;
		
		if(editBillForm.getBillFrequency().getSelectedValue()!=null && 
				editBillForm.getBillFrequency().getSelectedValue().toString().
				equals(BillFrequency.TWICE_MONTH.toString())){
			int selectedDay = new DateTime(editBillForm.getNextDueDate()).getDayOfMonth();
			if(editBillForm.getDay1()!=selectedDay && editBillForm.getDay2()!=selectedDay){
				throw new Exception("Either Day 1 or Day 2 must be equal to selected due day");
			}else if(editBillForm.getDay1()>editBillForm.getDay2()){					
				throw new Exception("Day 1 must be before Day 2");
			}else if(editBillForm.getDay1() == editBillForm.getDay2()){					
				throw new Exception("Day 1 must not be equal to Day 2");
			}
		}
		
		return valOk;
	}
	
	/**
	 * Check whether termination payment fields
	 * should be enabled
	 */
	public void checkLimitPaymentFieldsEnabled(){
		editBillForm.setAmountOPaymentsEnabled(editBillForm.isLimitBillPaymentsEnabled() && 
											   editBillForm.isLimitBillPaymentsSelected() && 
											   editBillForm.getLimitBillPaymentOptions().getSelectedValue()!= null && 
											   editBillForm.getLimitBillPaymentOptions().getSelectedValue().
											   		equals(LimitBillPayment.AMOUNT_OF_PAYMENTS));
		
		editBillForm.setTerminationDateEnabled(editBillForm.isLimitBillPaymentsEnabled() && 
											   editBillForm.isLimitBillPaymentsSelected() && 
											   editBillForm.getLimitBillPaymentOptions().getSelectedValue()!= null && 
											   editBillForm.getLimitBillPaymentOptions().getSelectedValue().
											   		equals(LimitBillPayment.TERMINATION_DATE));
	}
	
	/**
	 * Invoked when Termination Amount of Payments changes
	 * @throws Exception 
	 */
	public void onAmountOfPaymentsChange() throws Exception{
		Billing auxBill = createModel();
		editBillForm.setTerminationDate(auxBill.getTerminateDate());
	}
}
