package com.safebox.conf.ui;

import java.io.Serializable;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;

import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;
@Named
@ApplicationScoped
public class AppUI implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	/**
	 * Returns StatusOption Enum package path
	 * @return
	 */
	public String getStatusOptionPath(){
		return StatusOption.class.getName();
	}
	
	/**
	 * Returns BillFrequency Enum package path
	 * @return
	 */
	public String getBillFrequencyPath(){
		return BillFrequency.class.getName();
	}
	
	/**
	 * Returns AppIcons Enum package path
	 * @return
	 */
	public String getIconsPath(){
		return AppIcons.class.getName();
	}
	
	/**
	 * Returns DataTableSettings Enum package path
	 * @return
	 */
	public String getDataTableSettingsPath(){
		return DataTableSettings.class.getName();
	}
	
	/**
	 * Returns BillToDate Enum package path
	 * @return
	 */
	public String getBillToDatePath(){
		return BillToDate.class.getName();
	}
	
	/**
	 * Returns LoginMode Enum package path
	 * @return
	 */
	public String getLogInModePath(){
		return LoginMode.class.getName();
	}
}
