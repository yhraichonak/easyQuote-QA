package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class SideBarModule
{
    public static By SIDEBAR_SELECTOR=By.cssSelector("app-eq-header .bd-sidebar.active");
    public SideBarModule(SelenideElement elem) {
        this.element = elem;
    }
    public SelenideElement element;

    public SideBarModule(){
        element=Selenide.$(SIDEBAR_SELECTOR);
    }

}



