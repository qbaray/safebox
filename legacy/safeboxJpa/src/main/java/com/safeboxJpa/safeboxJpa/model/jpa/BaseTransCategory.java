package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=BaseTransCategory.TABLE)
public class BaseTransCategory extends AbstractModel<BaseTransCategory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="base_trans_categories";
	
	@Column(name = "category", nullable=false, length=60)	
	private String category;
	
	@Column(name = "is_system", length=1, columnDefinition="CHAR")	
	private String system;

	/**
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(String category) {
		this.category = category;
	}

	/**
	 * @return the isSystem
	 */
	public boolean isSystem() {
		return system!=null && system.equals("Y");
	}

	/**
	 * @param isSystem the isSystem to set
	 */
	public void setIsSystem(boolean isSystem) {
		this.system = isSystem?"Y":"N";
	}	
}
