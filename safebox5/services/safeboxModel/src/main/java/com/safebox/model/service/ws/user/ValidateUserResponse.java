package com.safebox.model.service.ws.user;

import com.safebox.model.schema.User;
import com.safebox.model.service.ws.response.ServiceResponse;

public class ValidateUserResponse extends ServiceResponse {

	private User user;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
