package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;

@FacesConverter("billFrequencyConverter")
public class BillFrequencyConverter extends AbstractEnumConverter<BillFrequency>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
		return find(arg2);
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
		return (arg2!=null?((BillFrequency)arg2).getValue():null);
	}

	@Override
	protected BillFrequency find(String key){
		for(BillFrequency billFreq: BillFrequency.values()){
			if(billFreq.getValue().equals(key)){
				return billFreq;
			}
		}
		
		return null;
	}
}
