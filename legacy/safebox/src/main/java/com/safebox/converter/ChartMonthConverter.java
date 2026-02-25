package com.safebox.converter;

import java.io.Serializable;
import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import javax.inject.Inject;

import com.common.service.DateTimeService;
import com.safebox.controllers.app.home.HomeForm;

@FacesConverter("chartMonthConverter")
public class ChartMonthConverter implements Converter, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private HomeForm homeForm;
	
	@Inject
	private DateTimeService dateTimeService;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
		return find(arg2);
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
		if(arg2==null){
			return null;
		}
		
		return dateTimeService.getMonthAt(Integer.parseInt(arg2.toString()));		
	}

	private Integer find(String monthName){
		if(monthName!=null){
			for(Map.Entry<Integer, String> entry: homeForm.getChartMonths().getOptions().entrySet()){
				if(entry.getValue().equals(monthName)){
					return entry.getKey();
				}
			}
		}
		
		return null;
	}
	
}
