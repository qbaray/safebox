package com.safebox.controllers.app.billing.autopay;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.safebox.controllers.app.billing.BillController;
import com.safebox.controllers.app.billing.BillForm;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.BillRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

/**
 * Controller class to handle Auto-PAymemnts
 * @author Rayko
 *
 */
@Named
@RequestScoped
public class RunAutoPayController extends EditDialogController<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private BillRepository billRepository;
	
	@Inject
	private RunAutoPayForm runAutoPayForm;
	
	@Inject
	private BillForm billForm;
	
	@Inject
	private AccountRepository accountRepository;
	
	@Inject
	private PlanningRepository planningRepository;
	
	@Inject
	private MessageService messageService;

	@Override
	public void save() throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void initializeForm(BillController parentController, Billing editModel) throws Exception {
		runAutoPayForm.setParentController(parentController);
		runAutoPayForm.setEditModelObj(editModel);
		populateEditField();
	}

	@Override
	public void populateEditField() throws Exception {
		List<Billing> listBills = billRepository.findAutoPaymentsToDate(billForm.getToDate());
		runAutoPayForm.setAutoPayBills(new ArrayList<AutoPayBill>());
		runAutoPayForm.setAccountsInPlanning(false);
		List<Account> checkedPlannningAccounts = new ArrayList<>();
		for(Billing bill: listBills) {
			AutoPayBill autoPayBill = new AutoPayBill(bill, accountRepository.findAllNotDeleted(), bill.getDefaultPayAccount());
			if(!runAutoPayForm.isAccountsInPlanning() && 
					!checkedPlannningAccounts.contains(bill.getDefaultPayAccount()) && 
					planningRepository.isAccountInOpenPlanning(bill.getDefaultPayAccount())) {
				
				runAutoPayForm.setAccountsInPlanning(true);
			}
			
			checkedPlannningAccounts.add(bill.getDefaultPayAccount());
			runAutoPayForm.getAutoPayBills().add(autoPayBill);
		}		
	}

	@Override
	public Billing createModel() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Invoked when account is changed. Account will be checked if planning is active for it
	 * @throws Exception 
	 */
	public void checkAccountsInPlanning() throws Exception{
		runAutoPayForm.setAccountsInPlanning(false);
		for(AutoPayBill autoPayBill: runAutoPayForm.getAutoPayBills()) {
			if(planningRepository.isAccountInOpenPlanning(autoPayBill.getListPayFromAccounts().getSelectedValue())) {
				runAutoPayForm.setAccountsInPlanning(true);
				break;
			}
		}
	}
}
