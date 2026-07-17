package com.bvps.auth;

import lombok.Data;

@Data
public class LoginResponse {
	int statusResponse;
	AuthenticationResponse data;
	String description;

	public LoginResponse() {
		super();
	}

	public LoginResponse(int statusResponse, AuthenticationResponse data, String description) {
		this.statusResponse = statusResponse;
		this.data = data;
		this.description = description;
	}

	public int getStatusResponse() {
		return statusResponse;
	}

	public void setStatusResponse(int statusResponse) {
		this.statusResponse = statusResponse;
	}

	public AuthenticationResponse getData() {
		return data;
	}

	public void setData(AuthenticationResponse data) {
		this.data = data;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
