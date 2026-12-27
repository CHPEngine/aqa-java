package com.qa.ui.config;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.screenshot;

public class UiTestBase implements BeforeEachCallback, AfterEachCallback {

    private static final String BASE_URL = System.getProperty("selenide.baseUrl", "https://www.sberbank.ru");

    static {
        Configuration.timeout = 10000;
        Configuration.headless = false;
        Configuration.browserSize = "1920x1080";
        Configuration.reportsFolder = "build/reports/tests/selenide";
        Configuration.savePageSource = true;
        Configuration.browser = "chrome";
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        Configuration.browserCapabilities = options;
        openMainPage();
    }

    @Override
    public void afterEach(ExtensionContext context) {
        attachScreenshot("after-test");
        closeWebDriver();
    }

    protected void openMainPage() {
        open(BASE_URL);
    }

    protected void attachScreenshot(String name) {
        try {
            String screenshotPath = screenshot("png");
            if (screenshotPath != null) {
                byte[] bytes = Files.readAllBytes(Paths.get(screenshotPath));
                Allure.addAttachment(name, new ByteArrayInputStream(bytes));
            }
        } catch (Exception e) {
            // ignore
        }
    }
}
