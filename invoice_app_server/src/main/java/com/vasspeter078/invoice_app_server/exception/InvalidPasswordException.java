package com.vasspeter078.invoice_app_server.exception;

public class InvalidPasswordException extends RuntimeException {

    private boolean captchaRequired;

    public InvalidPasswordException() {
        super("Password is invalid");
    }

    public InvalidPasswordException(boolean captchaRequired) {
        super("Password is invalid");
        this.captchaRequired = captchaRequired;
    }

    public boolean getCaptchaRequired() {
        return captchaRequired;
    }

    public void setCaptchaRequired(boolean captchaRequired) {
        this.captchaRequired = captchaRequired;
    }
}
