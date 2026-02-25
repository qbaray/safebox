package com.safebox.controllers.app.home;

import java.math.BigDecimal;
import java.util.List;

public class GroupedAccount {
	public GroupedAccount(List<AccountBox> listAccountBoxes, BigDecimal total){
		this.listAccountBoxes = listAccountBoxes;
		this.total = total;
		this.showAll=false;
	}
	
	private List<AccountBox> listAccountBoxes;
	
	private BigDecimal total;
	
	/**
	 * Flag to determine whether to display all hidden accounts in home screen
	 */
	private boolean showAll;

	public List<AccountBox> getListAccountBoxes() {
		return listAccountBoxes;
	}

	public void setListAccountBoxes(List<AccountBox> listAccountBoxes) {
		this.listAccountBoxes = listAccountBoxes;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public boolean isShowAll() {
		return showAll;
	}

	public void setShowAll(boolean showAll) {
		this.showAll = showAll;
	}		
}
