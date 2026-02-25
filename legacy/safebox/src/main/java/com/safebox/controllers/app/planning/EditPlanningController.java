package com.safebox.controllers.app.planning;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.joda.time.DateTime;
import org.primefaces.context.RequestContext;

import com.common.component.SessionViewForm;
import com.common.service.DateTimeService;
import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.PlanningAccountRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.services.MessageService;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningAccount;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Named
@RequestScoped
public class EditPlanningController extends EditDialogController<PlanningSetup, PlanningController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditPlanningForm editPlanningForm;
	
	@Inject
	private PlanningRepository planningService;
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private PlanningForm planningForm;
	
	@Inject
	private PlanningAccountRepository planningAccountService;
	
	@Inject
	private AppSession appSession;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {										
		PlanningSetup planningSetup = createModel();
		
		validateFields();
		
		if(editPlanningForm.getEditModelObj()==null){
			planningService.save(planningSetup);	
			if(planningForm.getListPlannings()==null){
				planningForm.setListPlannings(new OptionSelection<PlanningSetup, String>());
			}
			planningForm.getListPlannings().addOption(planningSetup, planningSetup.getPlanName());				
		}else{
			planningAccountService.deleteAllForPlanning(planningSetup);
			planningService.update(planningSetup);
		}
		
		if(planningSetup.getListAccounts()!=null){
			for(PlanningAccount planningAccount: planningSetup.getListAccounts()){
				planningAccountService.save(planningAccount);
			}
		}
		
		planningForm.getListPlannings().setSelectedValue(planningSetup);
		
		editPlanningForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(editPlanningForm.getEditModelObj()==null?"Planning created successfully":"Planning updated successfully");			
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}
	
	/**
	 * Generate a name for the planning based
	 * on dates selected
	 */
	public void generatePlanningName(){
		String fromMonth = "";
		String fromDay = "";
		
		if(editPlanningForm.getFromDate()!=null){
			DateTime dtFrom = new DateTime(editPlanningForm.getFromDate());		
			fromMonth = dateTimeService.getMonthAt(dtFrom.getMonthOfYear());
			fromDay = String.valueOf(dtFrom.getDayOfMonth());
		}
		
		String from = (fromMonth.length()>3?fromMonth.substring(0, 3):fromMonth) + 
					  "/" + fromDay;
		
		String toMonth = "";
		String toDay = "";
		
		if(editPlanningForm.getToDate()!=null){
			DateTime dtTo = new DateTime(editPlanningForm.getToDate());		
			toMonth = dateTimeService.getMonthAt(dtTo.getMonthOfYear());
			toDay = String.valueOf(dtTo.getDayOfMonth());
		}
		
		String to = (toMonth.length()>3?toMonth.substring(0, 3):toMonth) + 
					  "/" + toDay;
		
		editPlanningForm.setName(from + " - " + to);
	}
	
	/**
	 * Validate fields entry
	 */
	private void validateFields()throws Exception{
		if(editPlanningForm.getToDate().compareTo(editPlanningForm.getFromDate())<=0){
			throw new Exception("To Date must be later than Date From");
		}
	}
		
	@Override
	public void initializeForm(PlanningController parentController, PlanningSetup editModel) throws Exception {
		editPlanningForm.setParentController(parentController);
		editPlanningForm.setEditModelObj(editModel);
		
		populateEditField();
		
		List<Account> allAccounts = accountService.findAll();
		
		editPlanningForm.setListSelectedAccountsNotDeleted(new ArrayList<PlanningSelectAccount>());
		editPlanningForm.setListSelectedAccountsDeleted(new ArrayList<PlanningSelectAccount>());
		
		for(Account account: allAccounts){
			if(editModel!=null){
				if(PlanningAccount.listContainsAccount(editModel.getListAccounts(), account)){
					if(account.isDeleted()){
						editPlanningForm.getListSelectedAccountsDeleted().add(new PlanningSelectAccount(account, true));
					}else{
						editPlanningForm.getListSelectedAccountsNotDeleted().add(new PlanningSelectAccount(account, true));
					}
				}else{
					if(!account.isDeleted()){
						editPlanningForm.getListSelectedAccountsNotDeleted().add(new PlanningSelectAccount(account, false));
					}
				}
			}else{
				if(!account.isDeleted()){
					editPlanningForm.getListSelectedAccountsNotDeleted().add(new PlanningSelectAccount(account, false));
				}
			}			
		}
	}

	@Override
	public void populateEditField() throws Exception {
		if(editPlanningForm.getEditModelObj()!=null){
			editPlanningForm.setName(((PlanningSetup)editPlanningForm.getEditModelObj()).getPlanName());
			editPlanningForm.setAmount(((PlanningSetup)editPlanningForm.getEditModelObj()).getAmount());
			editPlanningForm.setFromDate(((PlanningSetup)editPlanningForm.getEditModelObj()).getFromDate());
			editPlanningForm.setToDate(((PlanningSetup)editPlanningForm.getEditModelObj()).getToDate());
		}else{
			editPlanningForm.setName("");
			editPlanningForm.setAmount(null);
			editPlanningForm.setFromDate(appSession.getClientDateTime().toDate());
			editPlanningForm.setToDate(null);
		}
	}

	@Override
	public PlanningSetup createModel() throws Exception {
		PlanningSetup planningSetup;
		if(editPlanningForm.getEditModelObj()!=null){
			planningSetup = editPlanningForm.getEditModelObj().createCopy();
			planningSetup.setPlanName(editPlanningForm.getName());			
			planningSetup.setToDate(editPlanningForm.getToDate());
			planningSetup.setAmount(editPlanningForm.getAmount());			
		}else{
			DateTime toDate = new DateTime(editPlanningForm.getToDate());
			planningSetup = PlanningSetup.createInstance(editPlanningForm.getName(), 
						editPlanningForm.getFromDate(), 
						(dateTimeService.createDateTime(toDate.getMonthOfYear(), 
								toDate.getDayOfMonth(), toDate.getYear(), 23, 59, 59)).toDate(), 
						editPlanningForm.getAmount(), 
						sessionProducer.getUser());
		}		
		
		planningSetup.setListAccounts(new ArrayList<PlanningAccount>());
		
		for(PlanningSelectAccount planSelectedAcc: editPlanningForm.getListSelectedAccountsDeleted()){
			if(planSelectedAcc.isSelected()){
				throw new Exception("A deleted Account has been selected for this Planning");
			}
		}
		
		for(PlanningSelectAccount planSelectedAcc: editPlanningForm.getListSelectedAccountsNotDeleted()){
			if(planSelectedAcc.isSelected()){
				planningSetup.getListAccounts().add(PlanningAccount.createInstance(planningSetup, planSelectedAcc.getAccount()));
			}
		}
		
		return planningSetup;
	}

}
