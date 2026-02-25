package com.safeboxJpa.safeboxJpa.model.jpa;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;


@Entity
@Table(name=User.TABLE)
@PrimaryKeyJoinColumn(name="ID", referencedColumnName="ID")
@DiscriminatorValue("C")
@NamedQueries({@NamedQuery(name=User.QUERY_FIND_BY_USERNAME_PASSWORD, query="SELECT u FROM User u LEFT JOIN u.defaultTransAccount a WHERE u.userName = :userName AND u.password = :password"),
	@NamedQuery(name=User.QUERY_FIND_BY_PATTERN, query="SELECT u FROM User u LEFT JOIN u.defaultTransAccount a WHERE u.patternLogin = :pattern")})
public class User extends Person<User>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="users";
	
	public static final String QUERY_FIND_BY_USERNAME_PASSWORD ="User.queryFindByUsernamePassword";
	public static final String QUERY_FIND_BY_PATTERN ="User.queryFindByPattern";
	
	public static final String PARAM_USERNAME = "userName";
	public static final String PARAM_PASSWORD = "password";
	public static final String PARAM_PATTERN = "pattern";
	
	public static User createUser(String firstName, String lastName, String email, String userName, String password){
		User user = new User();
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setEmail(email);
		user.setUserName(userName);
		user.setPassword(password);
		return user;
	}
	
	@Column(name = "cuser", nullable=false, length=60)	
	@AuditableField(columnAlias="Use Name")
	private String userName;
	
	@Column(name = "cpass", nullable=false, length=60)	
	@AuditableField(columnAlias="password",protectedField=true)
	private String password;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "reg_date")
	private Date regDate;
	
	@Column(name = "active", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Voided", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String active;
	
	@Column(name = "pattern_login", length=30)	
	@AuditableField(columnAlias="Pattern",protectedField=true)
	private String patternLogin;
	
	@Column(name = "reset_passcode", length=1, columnDefinition="CHAR")	
	private String resetPasscode;

	@JoinColumn(name = "default_trans_account",nullable=false)
	@AuditableField(columnAlias="Default Trans. Account", 					
					joinColumn="name")
	private Account defaultTransAccount;
	
	@Transient
	private transient boolean loggedIn;	
	
	@Transient
	private transient Map<String, Object> params;
	
	/**
	 * Add a param
	 * @param key
	 * @param value
	 * @throws Exception
	 */
	public void addParam(String key, Object value) {
		if(params==null) {
			params = new HashMap<String, Object>();
		}
		
		if(params.containsKey(key)) {
			params.remove(key);
		}
		
		params.put(key, value);
	}
	
	/**
	 * Get a param and remove it
	 * @param key
	 * @return
	 */
	public Object pullParam(String key) {
		Object theParam = null;
		if(params!=null && params.containsKey(key)) {
			theParam =  params.get(key);
			removeParam(key);
		}
		
		return theParam;
	}
	/**
	 * Get a param
	 * @param key
	 * @return
	 */	
	public Object getParam(String key) {
		if(params!=null && params.containsKey(key)) {
			return params.get(key);
		}
		
		return null;
	}
	
	/**
	 * Remove a param
	 * @param key
	 */
	public void removeParam(String key) {
		if(params!=null && params.containsKey(key)) {
			params.remove(key);
		}
	}
	
	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * @param userName the userName to set
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the regDate
	 */
	public Date getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate the regDate to set
	 */
	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return (active!=null && active.equals("Y"));
	}

	/**
	 * @param active the active to set
	 */
	public void setActive(boolean isActive) {
		this.active=(isActive?"Y":"N");
	}

	/**
	 * @return the patternLogin
	 */
	public String getPatternLogin() {
		return patternLogin;
	}

	/**
	 * @param patternLogin the patternLogin to set
	 */
	public void setPatternLogin(String patternLogin) {
		this.patternLogin = patternLogin;
	}

	/**
	 * @return the resetPasscode
	 */
	public boolean isResetPasscode() {
		return resetPasscode!=null && resetPasscode.equals("Y");
	}

	/**
	 * @param resetPasscode the resetPasscode to set
	 */
	public void setResetPasscode(boolean isResetPasscode) {
		this.resetPasscode = isResetPasscode?"Y":"N";
	}

	/**
	 * @return the loggedIn
	 */
	public boolean isLoggedIn() {
		return loggedIn;
	}

	/**
	 * @param loggedIn the loggedIn to set
	 */
	public void setLoggedIn(boolean loggedIn) {
		this.loggedIn = loggedIn;
	}	

	public Account getDefaultTransAccount() {
		return defaultTransAccount;
	}

	public void setDefaultTransAccount(Account defaultTransAccount) {
		this.defaultTransAccount = defaultTransAccount;
	}				
}
