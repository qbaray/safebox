package com.safebox.model.service.ws.response;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Parent service response class
 * @author ray
 *
 */
public class ServiceResponse {

	private boolean failed;
	
	private String responseMessage;
	
	private Integer responseCode;
	
	public ServiceResponse() {
		this.failed = false;
		this.responseMessage = null;
	}
	
	/**
	 * Set failure flag
	 * @param errorMessage
	 */
	@JsonIgnore
	public void setFailure(String errorMessage) {
		System.err.println(errorMessage);
		this.failed = true;
		this.responseMessage = errorMessage;
	}
	
	/**
	 * Set failure
	 * @param e
	 */
	@JsonIgnore
	public void setFailure(Exception e) {
		e.printStackTrace();
		String errorMessage = StringUtils.isEmpty(e.getMessage()) ? e.toString() : e.getMessage();
		setFailure(errorMessage);
	}
	
	/**
	 * Set success flag
	 * @param responseMessage
	 */
	@JsonIgnore
	public void setSuccess(String responseMessage) {
		this.failed = false;
		this.responseMessage = responseMessage;
	}

	public boolean isFailed() {
		return failed;
	}

	public void setFailed(boolean failed) {
		this.failed = failed;
	}

	public String getResponseMessage() {
		return responseMessage;
	}

	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}

	public Integer getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(Integer responseCode) {
		this.responseCode = responseCode;
	}
}

