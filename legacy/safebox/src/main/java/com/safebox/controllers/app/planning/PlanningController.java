package com.safebox.controllers.app.planning;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.PlanningRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Named
@RequestScoped
public class PlanningController extends PageController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	private PlanningForm planningForm;
	
	@Inject
	private PlanningRepository planningService;
	
	@Inject
	private EditPlanningController editPlanningController;	
	
	@Override
	public void refresh() throws Exception {
		PlanningSetup planSeetup = planningForm.getListPlannings().getSelectedValue();
		if(planSeetup!=null){
			planningForm.setListPlanningValues(planningService.getCalculatedPlanning(planSeetup));		
		}
	}	

	@Override
	public void initializeForm() throws Exception {
		if(planningForm.isInitialized()){
			return;
		}
		
		planningForm.setListPlannings(new OptionSelection<PlanningSetup, String>());
		
		planningForm.getListPlannings().addList(planningService.findAll(), "planName");		
		
		if(planningForm.getListPlannings().getOptions()!=null && !planningForm.getListPlannings().getOptions().isEmpty()){
			planningForm.getListPlannings().setSelectedElementAt(0);
		}
		
		refresh();
		
		planningForm.setInitialized(true);
	}
	
	/**
	 * Edit open planning
	 * @throws Exception 
	 */
	public void onEditPlanning() throws Exception{
		editPlanningController.initializeForm(this,  planningForm.getListPlannings().getSelectedValue());
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}
	
	/**
	 * When creating a new planning
	 * @throws Exception 
	 */
	public void onCreatePlanning() throws Exception{
		PlanningSetup planSetup = planningService.findOpen();
		if(planSetup == null){
			editPlanningController.initializeForm(this,  null);
			RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
		}else{
			throw new Exception(planSetup.getPlanName() + " is still open. Please close this open Planning.");
		}
	}
	
	/**
	 * Close current open planning
	 * @throws Exception 
	 */
	public void closePlanning() throws Exception{		
		planningForm.getListPlannings().getSelectedValue().setClosed(true);
		planningService.update(planningForm.getListPlannings().getSelectedValue());
	}
}
 