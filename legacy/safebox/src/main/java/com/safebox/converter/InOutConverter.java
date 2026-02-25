package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.enums.InOut;

@FacesConverter("inOutConverter")
public class InOutConverter extends AbstractEnumConverter<InOut>{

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
		return ((InOut)arg2).getValue();
	}	

	@Override
	protected InOut find(String key){
		for(InOut inOut: InOut.values()){
			if(inOut.getValue().equals(key)){
				return inOut;
			}
		}
		
		return null;
	}
}
