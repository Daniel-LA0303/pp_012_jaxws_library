package com.la.jaxws.library.utils.dto.user;

public class UserCreateDTO {

	private String username;

	private String email;

	private String password;

	// Getters y Setters

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getUsername() {
		return username;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
