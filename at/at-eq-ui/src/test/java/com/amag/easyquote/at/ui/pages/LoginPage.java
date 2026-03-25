package com.amag.easyquote.at.ui.pages;

import com.codeborne.selenide.*;
import com.amag.easyquote.at.utils.PropertiesHelper;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    static LoginPage pageInstance = null;
    static{
        Configuration.baseUrl= PropertiesHelper.getPropValue(PropertiesHelper.BASE_URL_PROP_NAME);
//        Configuration.downloadsFolder=System.getProperty("user.dir");

    }
    static public LoginPage getPage(boolean reInit) {

        if (reInit || (pageInstance == null)) {
            pageInstance = new LoginPage();
        }
        return pageInstance;
    }

    static public LoginPage getPage() {
        return getPage(false);
    }
   @Step
    public LoginPage open() {
       WebDriverException exception=null;
        int attempts=10;
        for (int i=0;i<attempts; i++) {
            try {
                Selenide.open("/");
                return this;
            } catch (WebDriverException ex) {
                sleep(500);
                exception=ex;
                continue;
            }
        }
       throw new RuntimeException("Unable to start browser after " + attempts + " attempts",exception);
    }

    public SelenideElement loginButton() {
        return $(By.xpath(".//button[@type='submit']"));
    }

    public ElementsCollection errorMessages() {
        return $$("p.Mui-error");
    }
    @Step
    public void tryLoginAs(String username, String password) {
        SelenideElement emailInput=$(By.xpath(".//input[@type='email']"));
        emailInput.shouldBe(Condition.visible).clear();
        emailInput.val(username);
        $(By.xpath(".//input[@type='password']")).val(password);
        loginButton().click();
    }
    @Step
    public LoginPage waitForPageLoaded() {
        $(By.xpath(".//input[@type='email']")).shouldBe(Condition.visible);
        return this;
    }
}
