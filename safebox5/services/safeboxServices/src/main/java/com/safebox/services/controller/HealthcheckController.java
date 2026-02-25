package com.safebox.services.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HealthcheckController {

	@CrossOrigin
	@RequestMapping(value = "/healthcheck", method = RequestMethod.GET)
	public String validateToken() {
		return "Service is up!";
	}
}
