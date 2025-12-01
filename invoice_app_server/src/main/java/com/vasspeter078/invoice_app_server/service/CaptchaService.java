package com.vasspeter078.invoice_app_server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class CaptchaService {

    private String recaptchaUrl = "https://www.google.com/recaptcha/api/siteverify";

    private RestTemplate restTemplate;

    private String secretKey = "6Le8ktArAAAAAMncmhL5fVJIJQwUgLMVWwAbMpsp";

    @Autowired
    public CaptchaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean verify(String token) {
        if (token == null || token.isEmpty()) return false;

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("secret", secretKey);
        params.add("response", token);

        GoogleResponse response = restTemplate.postForObject(recaptchaUrl, params, GoogleResponse.class);
        return response != null && response.getSuccess();
    }

    static class GoogleResponse {
        private boolean success;
        public boolean getSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }
    }

}
