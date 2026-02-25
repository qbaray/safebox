package com.safebox.controllers.app.billing;

import java.math.BigDecimal;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.BillRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@RequestScoped
public class BillPayController extends EditDialogController<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private BillPayForm billPayForm;
	
	@Inject
	private AccountRepository accountService;
		
	@Inject
	private BillRepository billRepository;
	
	@Inject
	private PlanningRepository planningRepository;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		if(!billRepository.determineWhetherPaymentsTerminate(billPayForm.getBillToPay(), true)){
			completeBillPayment();
		}else{
			RequestContext.getCurrentInstance().addCallbackParam("addOk", 2);
		}
	}

	/**
	 * Invoked when Yes button is clicked
	 * in Ter
	 * @throws Exception 
	 */
	public void doPay() throws Exception{
		completeBillPayment();
	}
	
	/**
	 * Perform actual payment on this bill
	 * @throws Exception
	 */
	private void completeBillPayment() throws Exception{
		billPayForm.getBillToPay().setApplyBillPayToAccount(billPayForm.getListPayFromAccounts().getSelectedValue());
		String message = billRepository.payBill(billPayForm.getBillToPay());				
		billPayForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(message);		
		RequestContext.getCurrentInstance().addCallbackParam("addOk", 1);
	}	
	
	@Override
	public void initializeForm(BillController parentController,
			Billing editModel) throws Exception {
		
		billPayForm.setParentController(parentController);
		((Billing)editModel).setAmountPaid(new BigDecimal(((Billing)editModel).getAmount().doubleValue() + ((Billing)editModel).getBalance().doubleValue()));
		billPayForm.setEditModelObj(editModel);		
		
		billPayForm.setListPayFromAccounts(new OptionSelection<Account, String>());
		
		billPayForm.getListPayFromAccounts().addList(accountService.findAllNotDeleted(), "name");
		billPayForm.getListPayFromAccounts().setSelectedValue(editModel.getDefaultPayAccount());
		billPayForm.setBillToPay(editModel);
		billPayForm.getBillToPay().setApplyBillPayToAccount(null);
		
		populateEditField();
		
		checkForSelectedAccountInPlanning();
	}

	@Override
	public void populateEditField() {
		billPayForm.setBillToPay((Billing) billPayForm.getEditModelObj());
	}

	@Override
	public Billing createModel() {		
		return null;
	}

	/**
	 * Check if selected account belongs to
	 * an open planning
	 * @throws Exception 
	 */
	public void checkForSelectedAccountInPlanning() throws Exception{
		billPayForm.setSelectedAccountInPlanning(planningRepository.isAccountInOpenPlanning(
				 billPayForm.getListPayFromAccounts().getSelectedValue()));
	}
}
