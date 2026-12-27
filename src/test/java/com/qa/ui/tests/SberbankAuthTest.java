package com.qa.ui.tests;

import com.codeborne.selenide.Selenide;
import com.qa.ui.config.UiTestBase;
import com.qa.ui.pages.LoginPage;
import com.qa.ui.pages.SberbankMainPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Condition.visible;
import static org.assertj.core.api.Assertions.assertThat;
import static com.codeborne.selenide.Selenide.$;

@Feature("SberBank Авторизация")
public class SberbankAuthTest extends UiTestBase {

    private SberbankMainPage mainPage;
    private LoginPage loginPage;

    @BeforeEach
    void setUpPages() {
        mainPage = new SberbankMainPage();
        loginPage = new LoginPage();
    }

    @AfterEach
    void tearDown() {
        attachScreenshot("after-test");
        Selenide.closeWebDriver();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Вход с неверными данными — ошибка")
    @Description("Открытие sberbank.ru, переход на страницу авторизации, ввод данных, проверка ошибки")
    void unauthorizedLoginShouldShowError() {
        openMainPage();
        attachScreenshot("step-main-page-opened");

        mainPage.clickOnlineBankButton();

        $("[aria-label='По логину и паролю']").shouldBe(visible);
        attachScreenshot("step-redirected-to-online-sberbank");

        loginPage.clickLoginByCredentials();
        attachScreenshot("step-login-form-visible");

        loginPage.verifyFormLabels();

        loginPage.fillLoginForm("test_login", "test_password");

        loginPage.clickSubmit();
        attachScreenshot("step-after-submit-login");

        String errorText = loginPage.getErrorMessageText();
        assertThat(errorText)
                .as("Текст ошибки должен содержать фразу 'Неверный логин или пароль'")
                .containsIgnoringCase("Неверный логин или пароль");

        System.out.println("[UI] Ошибка авторизации подтверждена: \"" + errorText + "\"");
    }
}
