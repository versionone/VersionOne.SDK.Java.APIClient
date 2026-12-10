package com.versionone.apiclient.exceptions;

import java.io.Serial;


/**
 * Exception thrown when the APIClient encounters a security exception (401)
 */
public class SecurityException extends ConnectionException {

	@Serial
	private static final long serialVersionUID = 1L;
	
	public SecurityException() {
		super("User Not Authorized", 401);
	}

}
