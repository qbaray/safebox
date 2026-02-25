package com.safebox.model.schema;

import java.util.Calendar;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateDeserializer;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.jsqlbuilder.annotations.Column;
import com.jsqlbuilder.annotations.EntityIdQualifier;
import com.jsqlbuilder.annotations.Id;
import com.jsqlbuilder.annotations.Table;
import com.jsqlbuilder.model.ModelAbstract;
import com.safebox.model.schema.idgegerator.IdGenerator;

@EntityIdQualifier(value="USR")
@Table(name = User.TABLE)
public class User extends ModelAbstract<User> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="users";
	
	public static final int TOKEN_LIFE_TIME_MINS = 10;
	
	@Id(name = "id", sequenceGenerator = IdGenerator.class)
	private String id;
	
	@Column(name = "user_name", length = 60, nullable = false)
	private String userName;
	
	@Column(name = "user_password", length = 60, nullable = false)
	private String password;
	
	@Column(name = "first_name", length = 60, nullable = false)
	private String firstName;
	
	@Column(name = "last_name", length = 60, nullable = false)
	private String lastName;
	
	@Column(name = "reg_date", nullable = false)
	@JsonSerialize(using = DateSerializer.class)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date registrationDate;
	
	@Column(name = "user_token", length = 40, nullable = false)
	private String userToken;
	
	@Column(name = "user_token_expiry", nullable = false)
	@JsonSerialize(using = DateSerializer.class)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date userTokenExpiryTime;
	
	public void clearAfterValidation() {
		this.userName = "";
		this.password = "";
		this.registrationDate = null;
		this.email = "";
	}
	
	@Column(name = "email", length = 80, nullable = false)
	private String email;
	
	@JsonIgnore
	public String getFullName() {
		return this.firstName + " " + this.lastName;
	}
	
	public void resetTokenExpiryTime() {
		final Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MINUTE, TOKEN_LIFE_TIME_MINS);
		this.userTokenExpiryTime = cal.getTime();
	}
	
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Date getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserToken() {
		return userToken;
	}

	public void setUserToken(String userToken) {
		this.userToken = userToken;
	}

	public Date getUserTokenExpiryTime() {
		return userTokenExpiryTime;
	}

	public void setUserTokenExpiryTime(Date userTokenExpiryTime) {
		this.userTokenExpiryTime = userTokenExpiryTime;
	}
}
