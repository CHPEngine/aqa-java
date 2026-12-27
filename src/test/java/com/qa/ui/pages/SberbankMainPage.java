package com.qa.ui.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SberbankMainPage {

    private final SelenideElement onlineBankButton = $("[aria-label='Перейти в СберБанк Онлайн']");

    public void clickOnlineBankButton() {
        onlineBankButton.shouldBe(visible).click();
    }
}
