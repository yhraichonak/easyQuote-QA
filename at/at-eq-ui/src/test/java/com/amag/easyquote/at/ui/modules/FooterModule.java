package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class FooterModule
{
    public static By FOOTER_SELECTOR=By.xpath("//button[contains(@class,'navbar-toggler')]/../..");
    public SelenideElement element;

    public FooterModule(){
        element=Selenide.$(FOOTER_SELECTOR);
    }

}



