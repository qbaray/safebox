package com.safeboxJpa.safeboxJpa.model.jpa;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.joda.time.DateTime;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=PlanningSetup.TABLE)
@NamedQueries({@NamedQuery(name=PlanningSetup.QUERY_FIND_OPEN, 
						   query="SELECT p FROM PlanningSetup p "
						   		+ "WHERE p.user = :user "
						   		+ "AND p.closed = 'N'"),
	@NamedQuery(name=PlanningSetup.QUERY_FIND_ALL, 
	   query="SELECT p FROM PlanningSetup p "
	   		+ "WHERE p.user = :user "
	   		+ "ORDER BY p.createdDate DESC")})
public class PlanningSetup extends AbstractModel<PlanningSetup>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String TABLE="planning_setup";
	
	public static final String QUERY_FIND_OPEN = "PlanningSetup.queryFindOpen";
	public static final String QUERY_FIND_ALL = "PlanningSetup.queryFindAll";
	
	public static final String PARAM_USER = "user";

	@Column(name = "plan_name", length=30, nullable=false)
	/*@AuditableField(columnAlias="Plan Name")*/
	private String planName;
	
	@Temporal(TemporalType.TIMESTAMP)
	/*@AuditableField(columnAlias="From Date")*/
	@Column(name = "date_from")	
	private Date fromDate;
	
	@Temporal(TemporalType.TIMESTAMP)
	/*@AuditableField(columnAlias="To Date")*/
	@Column(name = "date_to")	
	private Date toDate;
	
	@Column(name = "amount")	
	/*@AuditableField(columnAlias="Amount")*/
	private BigDecimal amount;
	
	@Column(name = "closed", length=1, columnDefinition="CHAR")
	/*@AuditableField(columnAlias="Closed", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})*/
	private String closed;	
	
	@Temporal(TemporalType.TIMESTAMP)
	/*@AuditableField(columnAlias="To Date")*/
	@Column(name = "created_date")	
	private Date createdDate;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@Transient
	private transient List<PlanningAccount> listAccounts;

	/**
	 * Create a {@link PlanningSetup} instance
	 * @param planName
	 * @param fromDate
	 * @param toDate
	 * @param amount
	 * @param user
	 * @return
	 */
	public static PlanningSetup createInstance(String planName, Date fromDate, Date toDate, BigDecimal amount, User user){
		PlanningSetup planningSetup = new PlanningSetup();
		
		planningSetup.setPlanName(planName);
		planningSetup.setFromDate(fromDate);
		planningSetup.setToDate(toDate);
		planningSetup.setAmount(amount);
		planningSetup.setUser(user);
		planningSetup.setClosed(false);
		planningSetup.setCreatedDate(new DateTime().toDate());
		
		return planningSetup;
	}
	
	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public boolean isClosed() {
		return closed!=null && closed.equals("Y");
	}

	public void setClosed(boolean isClosed) {
		this.closed = isClosed?"Y":"N";
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<PlanningAccount> getListAccounts() {
		return listAccounts;
	}

	public void setListAccounts(List<PlanningAccount> listAccounts) {
		this.listAccounts = listAccounts;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}	
}
