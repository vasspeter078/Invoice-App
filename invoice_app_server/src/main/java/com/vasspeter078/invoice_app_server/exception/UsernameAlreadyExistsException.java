package com.vasspeter078.invoice_app_server.exception;

public class UsernameAlreadyExistsException extends RuntimeException {

    public UsernameAlreadyExistsException(String username) {
        super("User already exists: " + username);
    }

}
