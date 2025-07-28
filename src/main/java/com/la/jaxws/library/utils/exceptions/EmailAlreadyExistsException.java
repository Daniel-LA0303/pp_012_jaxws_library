package com.la.jaxws.library.utils.exceptions;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EmailAlreadyExistsFault")
public class EmailAlreadyExistsException extends Exception {

	private final String faultInfo;

	public EmailAlreadyExistsException(String message, String faultInfo) {
		super(message);
		this.faultInfo = faultInfo;
	}

	public String getFaultInfo() {
		return faultInfo;
	}
}