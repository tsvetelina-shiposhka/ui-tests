package org.example.pages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LoginPage {

    @Value("${ui.base.url}")
    public String baseUrl;

    @Value("${ui.username}")
    public String username;

    @Value("${ui.password}")
    public String password;

    public final String usernameField = "username";
    public final String passwordField = "password";
    public final String loginButton = "login-button";
}
