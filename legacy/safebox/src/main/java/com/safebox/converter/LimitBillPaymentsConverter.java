package com.safebox.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.safebox.controllers.app.billing.LimitBillPayment;
import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;

@FacesConverter("limitBillPaymentsConverter")
public class LimitBillPaymentsConverter extends AbstractEnumConverter<LimitBillPayment>{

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
		return (value!=null?((LimitBillPayment)value).getValue():null);
	}

	@Override
	protected LimitBillPayment find(String key) {
		for(LimitBillPayment entry: LimitBillPayment.values()){
			if(entry.getValue().equals(key)){
				return entry;
			}
		}
		
		return null;
	}

}
