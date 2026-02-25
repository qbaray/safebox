package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=TransactionCategory.TABLE)
@NamedQueries({@NamedQuery(name=TransactionCategory.QUERY_FIND_ALL_CURRENT, query="SELECT t FROM TransactionCategory t WHERE t.user = :user AND (t.deleted = 'N' OR t.deleted IS NULL) ORDER BY t.category"),
	@NamedQuery(name=TransactionCategory.QUERY_FIND_ALL_DELETED, query="SELECT t FROM TransactionCategory t WHERE t.user = :user AND t.deleted = 'Y' ORDER BY t.category"),
	@NamedQuery(name=TransactionCategory.QUERY_FIND_ALL_CURRENT_IN_BOTH, query="SELECT t FROM TransactionCategory t "
			+ "WHERE t.user = :user AND (t.deleted = 'N' OR t.deleted IS NULL) "
			+ "AND (t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.IN OR t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) "
			+ "ORDER BY t.category"),
	@NamedQuery(name=TransactionCategory.QUERY_FIND_ALL_CURRENT_OUT_BOTH, query="SELECT t FROM TransactionCategory t WHERE t.user = :user AND (t.deleted = 'N' OR t.deleted IS NULL) "
					+ "AND (t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.OUT OR t.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) "
					+ "ORDER BY t.category"),
	@NamedQuery(name=TransactionCategory.QUERY_FIND_ALL_BY_BASE_CATEGORY, query="SELECT t FROM TransactionCategory t WHERE t.user = :user AND t.baseId = :baseId ORDER BY t.category")})
public class TransactionCategory extends AbstractModel<TransactionCategory> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="trans_categories";
	
	public static final String QUERY_FIND_ALL_CURRENT = "TransactionCategory.queryFindAllCurrent";
	public static final String QUERY_FIND_ALL_DELETED = "TransactionCategory.queryFindAllDeleted";
	public static final String QUERY_FIND_ALL_CURRENT_IN_BOTH = "TransactionCategory.queryFindAllCurrentInBoth";
	public static final String QUERY_FIND_ALL_CURRENT_OUT_BOTH = "TransactionCategory.queryFindAllCurrentOutBoth";
	public static final String QUERY_FIND_ALL_BY_BASE_CATEGORY = "TransactionCategory.queryFindAllByBaseCategory";
	
	public static final String PARAM_USER = "user";
	public static final String PARAM_BASE_ID = "baseId";
	
	@Column(name = "category", nullable=false, length=60)	
	@AuditableField(columnAlias="Category")
	private String category;
	
	@Column(name = "base_id", length=30)	
	private String baseId;

	@Column(name = "is_system", length=1, columnDefinition="CHAR")	
	private String system;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@Column(name = "in_out", length=1, columnDefinition="CHAR")	
	@Enumerated(EnumType.STRING)
	@AuditableField(columnAlias="Voided", 					
	mappedValues={@Mapped(key = "IN", value = "In"), 
		   @Mapped(key = "OUT", value = "Out"), @Mapped(key = "BOTH", value = "Both")})
	private InOut inOut;
	
	@Column(name = "is_deleted", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Inactive", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String deleted;
	
	@Column(name = "req_trans_acc", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Req. Trans. Account", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String reqTransAccount;

	public static TransactionCategory getBalanceAdjustmentCategory(final User user) {
		final TransactionCategory transactionCategory = new TransactionCategory();
		transactionCategory.setId("BALADJST" + user.getId());
		transactionCategory.setCategory("Balance Adjustment");
		transactionCategory.setBaseId(null);
		transactionCategory.setSystem(true);
		transactionCategory.setInOut(InOut.BOTH);
		transactionCategory.setDeleted(false);
		transactionCategory.setReqTransAccount(false);
		transactionCategory.setUser(user);
		return transactionCategory; 
	}
	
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
	 * @return the baseId
	 */
	public String getBaseId() {
		return baseId;
	}

	/**
	 * @param baseId the baseId to set
	 */
	public void setBaseId(String baseId) {
		this.baseId = baseId;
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
	 * @return the user
	 */
	public User getUser() {
		return user;
	}

	/**
	 * @param user the user to set
	 */
	public void setUser(User user) {
		this.user = user;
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

	public boolean isReqTransAccount() {
		return reqTransAccount!=null && reqTransAccount.equals("Y");
	}

	public void setReqTransAccount(boolean isReqTransAccount) {
		this.reqTransAccount = isReqTransAccount?"Y":"N";
	}		
}
