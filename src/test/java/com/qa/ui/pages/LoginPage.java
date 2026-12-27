package com.qa.ui.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement loginByCredentialsButton = $("[aria-label='По логину и паролю']");
    private final SelenideElement loginInput = $("[data-testid='input-text']");
    private final SelenideElement passwordInput = $("[data-testid='input-password']");
    private final SelenideElement submitButton = $("[data-testid='button-continue']");
    private final SelenideElement errorMessageElement = $("#password-error div p");
    private final SelenideElement loginLabel = $("#login-label");
    private final SelenideElement passwordLabel = $("#password-label");

    public void clickLoginByCredentials() {
        loginByCredentialsButton.shouldBe(visible).click();
    }

    public void verifyFormLabels() {
        loginLabel.shouldBe(visible).shouldHave(text("Логин"));
        passwordLabel.shouldBe(visible).shouldHave(text("Пароль"));
    }

    public void fillLoginForm(String login, String password) {
        loginInput.setValue(login);
        passwordInput.setValue(password);
    }

    public void clickSubmit() {
        submitButton.shouldBe(visible).click();
    }

    public String getErrorMessageText() {
        errorMessageElement.shouldBe(visible);
        return errorMessageElement.getText();
    }
}
