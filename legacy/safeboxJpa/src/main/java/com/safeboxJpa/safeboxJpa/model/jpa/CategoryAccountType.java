package com.safeboxJpa.safeboxJpa.model.jpa;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=CategoryAccountType.TABLE)
@NamedQueries({@NamedQuery(name=CategoryAccountType.QUERY_FIND_ALL_IN_BOTH_FOR_TYPE, 
								query="SELECT c FROM CategoryAccountType c JOIN FETCH c.category "
										+ "WHERE c.accountType = :accountType "
										+ "AND (c.category.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.IN OR "
												+ "c.category.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) "
										+ "AND (c.category.deleted IS NULL OR c.category.deleted = 'N') "
										+ "ORDER BY c.category.category"),
	@NamedQuery(name=CategoryAccountType.QUERY_FIND_ALL_OUT_BOTH_FOR_TYPE, 
	query="SELECT c FROM CategoryAccountType c JOIN FETCH c.category "
			+ "WHERE c.accountType = :accountType "
			+ "AND (c.category.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.OUT OR "
					+ "c.category.inOut = com.safeboxJpa.safeboxJpa.model.enums.InOut.BOTH) "
			+ "AND (c.category.deleted IS NULL OR c.category.deleted = 'N') "
			+ "ORDER BY c.category.category"),
	@NamedQuery(name=CategoryAccountType.QUERY_FIND_ALL_FOR_TYPE, 
	query="SELECT c FROM CategoryAccountType c JOIN FETCH c.category "
			+ "WHERE c.accountType = :accountType "
			+ "AND (c.category.deleted IS NULL OR c.category.deleted = 'N') "
			+ "ORDER BY c.category.category")})
public class CategoryAccountType extends AbstractModel<CategoryAccountType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="category_account_type";
	
	public static final String QUERY_FIND_ALL_IN_BOTH_FOR_TYPE = "CategoryAccountType.queryFindAllInBothForType";
	public static final String QUERY_FIND_ALL_OUT_BOTH_FOR_TYPE = "CategoryAccountType.queryFindAllOutBothForType";
	public static final String QUERY_FIND_ALL_FOR_TYPE = "CategoryAccountType.queryFindAllForType";
	
	public static final String PARAM_ACCOUNT_TYPE = "accountType";
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private TransactionCategory category;
	
	@ManyToOne
	@JoinColumn(name = "acc_type_id",nullable=false)	
	private AccountType accountType;
	
	/**
	 * Create a new instance of {@link CategoryAccountType}
	 * @return
	 */
	public static CategoryAccountType createInstance(TransactionCategory category, AccountType accountType){
		CategoryAccountType categoryAccountType = new CategoryAccountType();
		
		categoryAccountType.setCategory(category);
		categoryAccountType.setAccountType(accountType);
		
		return categoryAccountType;
	}
	
	/**
	 * Determine whether the passed in Category is in the list
	 * @param listElements
	 * @param category
	 * @return
	 */
	public static boolean listContainsCategory(List<CategoryAccountType> listElements, TransactionCategory category){
		for(CategoryAccountType categoryAccountType: listElements){
			if(categoryAccountType.getCategory().equals(category)){
				return true;
			}
		}
		
		return false;
	}

	public TransactionCategory getCategory() {
		return category;
	}

	public void setCategory(TransactionCategory category) {
		this.category = category;
	}

	public AccountType getAccountType() {
		return accountType;
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}	

}
