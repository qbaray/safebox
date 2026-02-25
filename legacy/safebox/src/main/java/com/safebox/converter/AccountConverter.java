package com.safebox.converter;

import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.jpa.Account;

@FacesConverter("accountConverter")
public class AccountConverter extends AbstractEntityConverter<Account, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}
