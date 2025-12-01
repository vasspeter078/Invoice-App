package com.vasspeter078.invoice_app_server.dto;

public class LoginDto {

    private String username;

    private String password;

    private String captchaToken;

    public LoginDto() {
    }

    public LoginDto(String username, String password, String captchaToken) {
        this.username = username;
        this.password = password;
        this.captchaToken = captchaToken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCaptchaToken() {
        return captchaToken;
    }

    public void setCaptchaToken(String captchaToken) {
        this.captchaToken = captchaToken;
    }
}
