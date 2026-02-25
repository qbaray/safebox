package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=TransactionDescription.TABLE)
@NamedQueries({@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_CURRENT_IN_BOTH, query="SELECT t FROM TransactionDescription t "
		+ "JOIN FETCH t.category c WHERE c = :category AND (t.deleted = 'N' OR t.deleted IS NULL) AND (t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.IN "
		+ "OR t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) ORDER BY t"),
@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_CURRENT_OUT_BOTH, query="SELECT t FROM TransactionDescription t JOIN FETCH t.category c "
		+ "WHERE c = :category AND (t.deleted = 'N' OR t.deleted IS NULL) AND (t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.OUT "
		+ "OR t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) ORDER BY t"),
@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_CURRENT, query="SELECT t FROM TransactionDescription t "
		+ "JOIN FETCH t.category c WHERE c = :category AND (t.deleted = 'N' OR t.deleted IS NULL) ORDER BY t"),
@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_DELETED, query="SELECT t FROM TransactionDescription t "
		+ "JOIN FETCH t.category c WHERE c = :category AND t.deleted = 'Y' ORDER BY t"),
@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_BY_BILL, query="SELECT t FROM TransactionDescription t "
		+ "JOIN FETCH t.category c WHERE c.user = :user AND t.bill = :bill ORDER BY t"),
@NamedQuery(name=TransactionDescription.QUERY_FIND_ALL_WITHIN_CATEGORIES, query="SELECT t FROM TransactionDescription t "
		+ "JOIN FETCH t.category c WHERE c IN :categories ORDER BY t")})
public class TransactionDescription extends AbstractModel<TransactionDescription> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="trans_descriptions";
	
	public static final String QUERY_FIND_ALL_CURRENT_IN_BOTH = "TransactionDescription.queryFindAllCurrentInBoth";
	public static final String QUERY_FIND_ALL_CURRENT_OUT_BOTH = "TransactionDescription.queryFindAllCurrentOutBoth";
	public static final String QUERY_FIND_ALL_CURRENT = "TransactionDescription.queryFindAllCurrent";
	public static final String QUERY_FIND_ALL_DELETED = "TransactionDescription.queryFindAllDeleted";
	public static final String QUERY_FIND_ALL_BY_BILL = "TransactionDescription.queryFindAllByBill";
	public static final String QUERY_FIND_ALL_WITHIN_CATEGORIES = "TransactionDescription.queryFindAllWithinCategories";
	
	public static final String PARAM_USER = "user";
	public static final String PARAM_BILL = "bill";
	public static final String PARAM_CATEGORY = "category";
	public static final String PARAM_CATEGORIES = "categories";		

	public static final String CREDIT_BALANCE_ADJUSTMENT_ID = "CRDBALADJ";
	
	@Column(name = "description", nullable=false, length=199)	
	@AuditableField(columnAlias="Description")
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private TransactionCategory category;
	
	@Column(name = "is_system", length=1, columnDefinition="CHAR")	
	private String system;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "in_out", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Voided", 					
	mappedValues={@Mapped(key = "IN", value = "In"), 
		   @Mapped(key = "OUT", value = "Out"), @Mapped(key = "BOTH", value = "Both")})
	private InOut inOut;
	
	@Column(name = "is_deleted", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Voided", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String deleted;
			
	@ManyToOne
	@JoinColumn(name = "bill_id")
	private Billing bill;	
	
	public static TransactionDescription getAdjustCreditBalanceDescription(final User user) {
		final TransactionCategory transactionCategory = TransactionCategory.getBalanceAdjustmentCategory(user);
		final TransactionDescription transactionDescription = new TransactionDescription();
		transactionDescription.setId(CREDIT_BALANCE_ADJUSTMENT_ID + user.getId());
		transactionDescription.setDescription("Credit Balance Adjustment");
		transactionDescription.setCategory(transactionCategory);
		transactionDescription.setSystem(true);
		transactionDescription.setInOut(InOut.BOTH);
		transactionDescription.setDeleted(false);
		transactionDescription.setBill(null);
		return transactionDescription;
	}
	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the category
	 */
	public TransactionCategory getCategory() {
		return category;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(TransactionCategory category) {
		this.category = category;
	}

	/**
	 * @return the system
	 */
	public boolean isSystem() {
		return system!=null && system.equals("Y");
	}

	/**
	 * @param system the system to set
	 */
	public void setSystem(boolean  isSystem) {
		this.system = isSystem?"Y":"N";
	}	

	
	/**
	 * @return the inOut
	 */
	public InOut getInOut() {
		return inOut;
	}

	/**
	 * @param inOut the inOut to set
	 */
	public void setInOut(InOut inOut) {
		this.inOut = inOut;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted!=null && deleted.equals("Y");
	}

	/**
	 * @param deleted the deleted to set
	 */
	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}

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
}
