package com.safebox.converter;

import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;

@FacesConverter("accountGroupConverter")
public class AccountGroupConverter extends AbstractEntityConverter<AccountGroup, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
