package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;
import javax.inject.Inject;

import com.safebox.repositories.PlanningAccountRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@FacesConverter("planningSetupConverter")
public class PlanningSetupConverter extends AbstractEntityConverter<PlanningSetup, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private PlanningAccountRepository planningAccountService;
	
	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
		PlanningSetup planningSetup = (PlanningSetup) super.getAsObject(arg0, arg1, arg2);
		
		if(planningSetup!=null){
			planningSetup.setListAccounts(planningAccountService.findAllForPlanning(planningSetup));
		}
		
		return planningSetup;
	}

}
