package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=BillDetail.TABLE)
@NamedQueries({@NamedQuery(name=BillDetail.QUERY_FIND_BY_BILL, query="SELECT d FROM BillDetail d WHERE d.bill = :bill")})
public class BillDetail extends AbstractModel<BillDetail>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="bill_detail";
	
	public static final String QUERY_FIND_BY_BILL = "BillDetail.queryFindByBill";
	
	public static final String PARAM_BILL = "bill"; 

	@ManyToOne
	@JoinColumn(name = "bill_id")
	private Billing bill;
	
	@Column(name="detail_name", length=60)
	private String detailName;
	
	@Column(name="detail_value", length=60)
	private String detailValue;

	/**
	 * @return the bill
	 */
	public Billing getBill() {
		return bill;
	}

	/**
	 * @param bill the bill to set
	 */
	public void setBill(Billing bill) {
		this.bill = bill;
	}

	/**
	 * @return the detailName
	 */
	public String getDetailName() {
		return detailName;
	}

	/**
	 * @param detailName the detailName to set
	 */
	public void setDetailName(String detailName) {
		this.detailName = detailName;
	}

	/**
	 * @return the detailValue
	 */
	public String getDetailValue() {
		return detailValue;
	}

	/**
	 * @param detailValue the detailValue to set
	 */
	public void setDetailValue(String detailValue) {
		this.detailValue = detailValue;
	}
	
}
