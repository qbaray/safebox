package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.enums.BugReportOption;

@FacesConverter("bugReportOptionConverter")
public class BugReportOptionConverter extends AbstractEnumConverter<BugReportOption>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		return find(value);
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		return (value!=null?((BugReportOption)value).getOption():null);
	}

	@Override
	protected BugReportOption find(String key) {
		for(BugReportOption option: BugReportOption.values()){
			if(option.getOption().equals(key)){
				return option;
			}
		}
		
		return null;
	}

}
