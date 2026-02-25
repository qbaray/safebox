package com.safeboxJpa.safeboxJpa.model.jpa;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PostLoad;
import javax.persistence.Table;
import javax.persistence.Transient;
import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=Account.TABLE)
@NamedQueries({@NamedQuery(name=Account.QUERY_FIND_ALL_CURRENT, query="SELECT a FROM Account a "
		+ "JOIN FETCH a.accountType t WHERE t.user = :user AND (a.deleted = 'N' OR a.deleted IS NULL) ORDER BY a.name"),
	@NamedQuery(name=Account.QUERY_FIND_ALL_CURRENT_EXCLUDE, query="SELECT a FROM Account a JOIN FETCH a.accountType t WHERE t.user = :user AND a != :account AND (a.deleted = 'N' OR a.deleted IS NULL) ORDER BY a.name"),
	@NamedQuery(name=Account.QUERY_FIND_ALL_DELETED, query="SELECT a FROM Account a JOIN FETCH a.accountType t WHERE t.user = :user AND a.deleted = 'Y' ORDER BY a.name"),
	@NamedQuery(name=Account.QUERY_FIND_ALL, query="SELECT a FROM Account a "
			+ "JOIN FETCH a.accountType t WHERE t.user = :user ORDER BY a.name")})
public class Account extends AbstractModel<Account> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="accounts";
	
	public static final String QUERY_FIND_ALL_CURRENT = "Account.queryFindAllCurrent";
	public static final String QUERY_FIND_ALL_CURRENT_EXCLUDE = "Account.queryFindAllCurrentExclude";
	public static final String QUERY_FIND_ALL_DELETED = "Account.queryFindAllDeleted";
	public static final String QUERY_FIND_ALL = "Account.queryFindAll";
	
	public static final String PARAM_USER = "user";
	public static final String PARAM_ACCOUNT = "account";	
	
	@Column(name = "name", length=60, nullable=false)
	@AuditableField(columnAlias="Account Name")
	private String name;

	@ManyToOne
	@JoinColumn(name = "acctype",nullable=false)
	@AuditableField(columnAlias="Account Type", 					
					joinColumn="type")
	private AccountType accountType;
	
	@Column(name = "acclimit")
	@AuditableField(columnAlias="Limit")
	private BigDecimal accountLimit;
	
	@Column(name = "isdeleted", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Deleted", 					
					mappedValues={@Mapped(key = "true", value = "Yes"), 
						   @Mapped(key = "false", value = "No")})
	private String deleted;
	
	@Column(name = "round_up", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Round Up", 	
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String roundUp;
	
	@Column(name = "floor_balance")	
	private BigDecimal floorBalance;
	
	@Column(name = "balance")	
	private BigDecimal realBalance;
	
	@ManyToOne
	@JoinColumn(name = "group_id",nullable=false)
	@AuditableField(columnAlias="Account Group", 					
					joinColumn="groupName")
	private AccountGroup accountGroup;
	
	@Transient
	private transient BigDecimal availableBalance;
	
	@Transient
	private transient BigDecimal creditBalance;
	
	@Transient
	private transient BigDecimal usedPercentage;
	
	@Column(name = "hide_home", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Hide from Home", 	
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String hideFromHome;
	
	@Override
	protected void initialize() {
		this.setDeleted(false);
	}
	
	/**
	 * Create an instance of {@link Account}
	 * @param name
	 * @param accountType
	 * @param isRoundUp
	 * @param floorBalance
	 * @param accountLimit
	 * @param accountGroup
	 * @return
	 */
	public static Account createInstance(String name, 
										 AccountType accountType, 
										 boolean isRoundUp, 
										 BigDecimal floorBalance, 
										 BigDecimal accountLimit, 
										 AccountGroup accountGroup){
		
		Account account = new Account();
		
		account.setName(name);
		account.setAccountType(accountType);
		account.setRoundUp(isRoundUp);
		account.setFloorBalance(floorBalance);
		account.setAccountLimit(accountLimit);
		account.setAccountGroup(accountGroup);
		
		return account;
	}
	
	@PostLoad
	public void afterLoad(){
		if(floorBalance == null){
			floorBalance = BigDecimal.ZERO;
		}
		
		if(realBalance==null){
			realBalance = BigDecimal.ZERO;
		}
		if(creditBalance == null) {
			creditBalance = BigDecimal.ZERO;
		}
		final BigDecimal rb = new BigDecimal(realBalance.doubleValue());
		availableBalance = realBalance.subtract(floorBalance);
		if(accountLimit != null && accountLimit.doubleValue() > 0) {
			Double perc = 100 - ((rb.doubleValue() * 100) / accountLimit.doubleValue());
			usedPercentage = new BigDecimal(perc.intValue());			
			creditBalance = new BigDecimal(accountLimit.doubleValue() - rb.doubleValue());
		}
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the accountType
	 */
	public AccountType getAccountType() {
		return accountType;
	}

	/**
	 * @param accountType the accountType to set
	 */
	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}

	/**
	 * @return the accountLimit
	 */
	public BigDecimal getAccountLimit() {
		return accountLimit;
	}

	/**
	 * @param accountLimit the accountLimit to set
	 */
	public void setAccountLimit(BigDecimal accountLimit) {
		this.accountLimit = accountLimit;
	}

	

	/**
	 * @return the roundUp
	 */
	public boolean isRoundUp() {
		return roundUp!=null && roundUp.equals("Y");
	}

	/**
	 * @param roundUp the roundUp to set
	 */
	public void setRoundUp(boolean isRoundUp) {
		this.roundUp = isRoundUp?"Y":"N";
	}

	/**
	 * @return the floorBalance
	 */
	public BigDecimal getFloorBalance() {
		return floorBalance;
	}

	/**
	 * @param floorBalance the floorBalance to set
	 */
	public void setFloorBalance(BigDecimal floorBalance) {
		this.floorBalance = floorBalance;
	}

	/**
	 * @return the realBalance
	 */
	public BigDecimal getRealBalance() {
		return realBalance;
	}

	/**
	 * @param realBalance the realBalance to set
	 */
	public void setRealBalance(BigDecimal realBalance) {
		this.realBalance = realBalance;
	}

	/**
	 * @return the availableBalance
	 */
	public BigDecimal getAvailableBalance() {
		return availableBalance;
	}

	/**
	 * @param availableBalance the availableBalance to set
	 */
	public void setAvailableBalance(BigDecimal availableBalance) {
		this.availableBalance = availableBalance;
	}

	/**
	 * @return the usedPercentage
	 */
	public BigDecimal getUsedPercentage() {
		return usedPercentage;
	}

	/**
	 * @param usedPercentage the usedPercentage to set
	 */
	public void setUsedPercentage(BigDecimal usedPercentage) {
		this.usedPercentage = usedPercentage;
	}

	public AccountGroup getAccountGroup() {
		return accountGroup;
	}

	public void setAccountGroup(AccountGroup accountGroup) {
		this.accountGroup = accountGroup;
	}

	public boolean isHideFromHome() {
		return hideFromHome!=null && hideFromHome.equals("Y");
	}

	public void setHideFromHome(boolean isHideFromHome) {
		this.hideFromHome = isHideFromHome?"Y":"N";
	}

	public boolean isDeleted() {
		return deleted!=null && deleted.equals("Y");
	}

	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}

	public BigDecimal getCreditBalance() {
		return creditBalance;
	}

	public void setCreditBalance(BigDecimal creditBalance) {
		this.creditBalance = creditBalance;
	}				
}
