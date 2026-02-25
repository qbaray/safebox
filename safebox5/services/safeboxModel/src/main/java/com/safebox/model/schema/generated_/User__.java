package com.safebox.model.schema.generated_;


import com.jsqlbuilder.jsqlbuilder.SingleColumnField;
import com.safebox.model.schema.User;
import java.util.Date;
import java.util.Arrays;
import java.util.List;


public class User__ {

	public static final SingleColumnField userName = new SingleColumnField(User.class, String.class, "user_name", "userName", "usr");
	public static final SingleColumnField password = new SingleColumnField(User.class, String.class, "user_password", "password", "usr");
	public static final SingleColumnField firstName = new SingleColumnField(User.class, String.class, "first_name", "firstName", "usr");
	public static final SingleColumnField lastName = new SingleColumnField(User.class, String.class, "last_name", "lastName", "usr");
	public static final SingleColumnField registrationDate = new SingleColumnField(User.class, Date.class, "reg_date", "registrationDate", "usr");
	public static final SingleColumnField userToken = new SingleColumnField(User.class, String.class, "user_token", "userToken", "usr");
	public static final SingleColumnField userTokenExpiryTime = new SingleColumnField(User.class, Date.class, "user_token_expiry", "userTokenExpiryTime", "usr");
	public static final SingleColumnField email = new SingleColumnField(User.class, String.class, "email", "email", "usr");
	public static final SingleColumnField id = new SingleColumnField(User.class, String.class, "id", "id", "usr");


	public static SingleColumnField _new(final SingleColumnField singleColumnField) {
		return SingleColumnField.newInstance(singleColumnField);
	}


	public static final String QUALIFIER = "usr";


	public static final List<SingleColumnField> allFields = Arrays.asList(userName, password, firstName, lastName, registrationDate, userToken, userTokenExpiryTime, email, id);
}
