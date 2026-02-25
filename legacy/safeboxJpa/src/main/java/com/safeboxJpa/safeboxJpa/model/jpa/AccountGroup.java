package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=AccountGroup.TABLE)
@NamedQueries({@NamedQuery(name=AccountGroup.QUERY_FIND_ALL_CURRENT, query="SELECT g FROM AccountGroup g WHERE g.deleted='N' AND g.user = :user ORDER BY g.groupName"), 
	@NamedQuery(name=AccountGroup.QUERY_FIND_ALL_DELETED, query="SELECT g FROM AccountGroup g WHERE g.deleted='Y' AND g.user = :user ORDER BY g.groupName")})
public class AccountGroup extends AbstractModel<AccountGroup> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="account_groups";
	
	public static final String QUERY_FIND_ALL_CURRENT = "AccountGroup.queryFindAllCurrent";
	public static final String QUERY_FIND_ALL_DELETED = "AccountGroup.queryFindAllDeleted";
	
	public static final String PARAM_USER = "user";

	@Override
	protected void initialize(){
		setDeleted(false);
	}
	
	@Column(name="group_name", length=60, nullable=false)
	@AuditableField(columnAlias="Group Name")
	private String groupName;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@Column(name = "is_deleted", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Deleted", 	
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String deleted;
	
	
	
	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}	
	
	public boolean isDeleted() {		
		return deleted!=null && deleted.equals("Y");
	}

	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}
}
