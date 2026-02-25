package com.safebox.converter;

import javax.faces.convert.FacesConverter;

import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

/**
 * Converter for Transaction Description lists
 * @author Rainier Diaz
 *
 */
@FacesConverter("transactionDerscriptionConverter")
public class TransactionDescriptionConverter extends AbstractEntityConverter<TransactionDescription, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}
