package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.safebox.conf.ui.StatusOption;

@FacesConverter("statusOptionConverter")
public class StatusOptionConverter extends AbstractEnumConverter<StatusOption>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public Object getAsObject(FacesContext context, UIComponent component,
			String value) {
		return find(value);
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component,
			Object value) {
		return ((StatusOption)value).getValue();
	}
	
	@Override
	protected StatusOption find(String key){
		for(StatusOption enumeration: StatusOption.values()){
			if(enumeration.getValue().equals(key)){
				return enumeration;
			}
		}
		
		return null;
	}

}
