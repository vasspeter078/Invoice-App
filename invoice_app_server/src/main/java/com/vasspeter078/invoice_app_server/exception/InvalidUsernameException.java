package com.vasspeter078.invoice_app_server.exception;

public class InvalidUsernameException extends RuntimeException {

    public InvalidUsernameException(String username) {
        super("Username is invalid: " + username);
    }

}
