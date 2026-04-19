package com.harshalg.automation.ui.pages;

import com.harshalg.automation.config.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(css = "[data-test='username']")
    private WebElement usernameInput;

    @FindBy(css = "[data-test='password']")
    private WebElement passwordInput;

    @FindBy(css = "[data-test='login-button']")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    public LoginPage open() {
        driver.get(ConfigReader.uiBaseUrl());
        return this;
    }

    public void login(String username, String password) {
        if (username != null && !username.isEmpty()) {
            type(usernameInput, username);
        }
        if (password != null && !password.isEmpty()) {
            type(passwordInput, password);
        }
        click(loginButton);
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }

    public boolean isErrorVisible() {
        return isDisplayed(errorMessage);
    }
}
