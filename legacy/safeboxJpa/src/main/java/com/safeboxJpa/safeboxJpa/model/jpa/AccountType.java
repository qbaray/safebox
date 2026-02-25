package com.safeboxJpa.safeboxJpa.model.jpa;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=AccountType.TABLE)
@NamedQueries({@NamedQuery(name=AccountType.QUERY_FIND_ALL_CURRENT, query="SELECT t FROM AccountType t WHERE t.user = :user AND (t.deleted = 'N' OR t.deleted IS NULL)"),
	@NamedQuery(name=AccountType.QUERY_FIND_ALL_DELETED, query="SELECT t FROM AccountType t WHERE t.user = :user AND t.deleted = 'Y'")})
public class AccountType extends AbstractModel<AccountType> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String QUERY_FIND_ALL_CURRENT = "AccountType.queryFindAllCurrent";	
	public static final String QUERY_FIND_ALL_DELETED = "AccountType.queryFindAllDeleted";
	
	public static final String TABLE="acctypes";
	
	public static final String PARAM_USER = "user";
	
	@Column(name = "acctype", length=60, nullable=false)
	@AuditableField(columnAlias="Type")
	private String type;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@Column(name = "isdeleted", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Deleted", 	
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String deleted;
	
	@Column(name = "haslimit", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Deleted", 	
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String hasLimit;	
	
	/**
	 * List of categories associated to this account type
	 */
	@Transient
	private transient List<CategoryAccountType> listCategories;
	
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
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
	 * @return the hasLimit
	 */
	public boolean isHasLimit() {
		return hasLimit!=null && hasLimit.equals("Y");
	}

	/**
	 * @param hasLimit the hasLimit to set
	 */
	public void setHasLimit(boolean isHasLimit) {
		this.hasLimit = isHasLimit?"Y":"N";
	}

	public List<CategoryAccountType> getListCategories() {
		return listCategories;
	}

	public void setListCategories(List<CategoryAccountType> listCategories) {
		this.listCategories = listCategories;
	}	
}
