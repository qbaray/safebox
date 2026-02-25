package com.safebox.converter;

import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@FacesConverter("accountTypeConverter")
public class AccountTypeConverter extends AbstractEntityConverter<AccountType, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	

}
