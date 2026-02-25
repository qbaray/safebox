package com.safebox.controllers.app.planning;

import java.util.List;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Named
@ViewScoped
public class PlanningForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of calculated planning values
	 */
	private List<PlanningValue> listPlanningValues;
	
	/**
	 * List of all planning
	 */
	private OptionSelection<PlanningSetup, String> listPlannings;
		
	public List<PlanningValue> getListPlanningValues() {
		return listPlanningValues;
	}

	public void setListPlanningValues(List<PlanningValue> listPlanningValues) {
		this.listPlanningValues = listPlanningValues;
	}

	public OptionSelection<PlanningSetup, String> getListPlannings() {
		return listPlannings;
	}

	public void setListPlannings(OptionSelection<PlanningSetup, String> listPlannings) {
		this.listPlannings = listPlannings;
	}	
}
