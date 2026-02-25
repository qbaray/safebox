package com.safebox.controllers.app.accountType;

import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

/**
 * Value object for selected categorues
 * for a given Account Type
 * @author Ray-Lptp
 *
 */
public class CategorySelect {

	public CategorySelect(TransactionCategory category, boolean selected){
		this.category = category;
		this.selected = selected;
	}
	
	private TransactionCategory category;
	
	private boolean selected;

	public TransactionCategory getCategory() {
		return category;
	}

	public void setCategory(TransactionCategory category) {
		this.category = category;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}	
}
