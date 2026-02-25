package com.safebox.model.service.ws.user;

import com.safebox.model.schema.User;

/**
 * Request class for calls to Register a User
 * @author Ray
 *
 */
public class RegisterUserRequest {

	private User user;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
