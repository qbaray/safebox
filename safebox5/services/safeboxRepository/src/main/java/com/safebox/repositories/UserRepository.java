package com.safebox.repositories;

import java.sql.ResultSet;
import java.util.Calendar;
import java.util.UUID;

import com.jsqlbuilder.jsqlbuilder.JSqlBuilder;
import com.jsqlbuilder.jsqlbuilder.JSqlBuilderCompareOperator;
import com.safebox.model.schema.User;
import com.safebox.model.schema.generated_.User__;


/**
 * Repository class for User
 * @author Ray
 *
 */
public class UserRepository extends AppTransactionalRepository<User> {

	/**
	 * Save a User
	 * @param user
	 * @throws Exception 
	 */
	public String save(final User user) throws Exception {
		try {						
			super.save(user);
		} catch(Exception e) {
			if(e.toString().contains("idx_user_name")) {
				throw new Exception("Username already exists");
			} else if(e.toString().contains("idx_user_email")) {
				throw new Exception("Email address is already in use");
			} else {
				throw e;
			}
		}
		return user.getId();
	}
	
	/**
	 * Find a user by its email
	 * @param email
	 * @return
	 * @throws Exception 
	 */
	public User findByEmail(final String email) throws Exception {
		final JSqlBuilder cSQL = resolveSelect().where(User__.email, JSqlBuilderCompareOperator.EQUALS);
		return executeSingleResultQuery(cSQL.build(), buildQueryParams(email), true);
	}
	
	public boolean isValidToken(final String token) throws Exception {
		final JSqlBuilder cSQL = resolveSelect().where(User__.userToken, JSqlBuilderCompareOperator.EQUALS);
		final User user = executeSingleResultQuery(cSQL.build(), buildQueryParams(token), true);
		return user.getUserTokenExpiryTime().compareTo(Calendar.getInstance().getTime()) > 0;
	} 
	
	/**
	 * Validate User credentials
	 * @param userName
	 * @param password
	 * @return null if invalid credentials or User found
	 * @throws Exception
	 */
	public User validateLogin(final String userName, final String password) throws Exception {		
		final JSqlBuilder cSQL = resolveSelect().where(User__.userName, JSqlBuilderCompareOperator.EQUALS).and(User__.password, JSqlBuilderCompareOperator.EQUALS);
		final User user = executeSingleResultQuery(cSQL.build(),buildQueryParams(userName, password), true);
		if(user != null) {
			final String token = user.getId() + UUID.randomUUID().toString();
			user.setUserToken(token);
			user.resetTokenExpiryTime();
			super.update(user, null, true);
			user.clearAfterValidation();
		}
		return user;
	}
	
	@Override
	public User mapResultSet(ResultSet rs) throws Exception {
		final JSqlBuilder jSqlBuilder = getJSqlBuilderInstance();
		final User user = new User();
		user.setId(jSqlBuilder.resultSet().getString(rs, User__.id));
		user.setUserName(jSqlBuilder.resultSet().getString(rs, User__.userName));
		user.setPassword(jSqlBuilder.resultSet().getString(rs, User__.password));
		user.setFirstName(jSqlBuilder.resultSet().getString(rs, User__.firstName));
		user.setLastName(jSqlBuilder.resultSet().getString(rs, User__.lastName));
		user.setRegistrationDate(jSqlBuilder.resultSet().getDate(rs, User__.registrationDate));
		user.setEmail(jSqlBuilder.resultSet().getString(rs, User__.email));
		user.setUserToken(jSqlBuilder.resultSet().getString(rs, User__.userToken));
		user.setUserTokenExpiryTime(jSqlBuilder.resultSet().getTimestamp(rs, User__.userTokenExpiryTime));
		return user;
	}
	
	@Override
	protected JSqlBuilder resolveSelect() {
		return JSqlBuilder.getInstance().select(User__.allFields).from(User.class);
	}
}
