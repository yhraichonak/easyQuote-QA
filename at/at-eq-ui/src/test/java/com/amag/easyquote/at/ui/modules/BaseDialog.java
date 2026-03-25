package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class BaseDialog {
    static final String MODAL_CONTAINER_LOCATOR_STRING="div.modal-dialog";
    static final String MODAL_HEADER_LOCATOR_STRING=".modal-title";
    public static  String MODAL_BY_HEADER_TEMPLATE=".//div[@class='modal-header' and contains(.,\"%s\")]/..";
    public static  String MODAL_BY_HEADER_TEMPLATE2=".//div[@class='modal-header' and (contains(.,\"%s\") or contains(.,\"%s\"))]/..";
    public static  String MODAL_BY_HEADER_TEMPLATE3=".//div[@class='modal-header' and (contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\"))]/..";
    public static  String MODAL_BY_HEADER_TEMPLATE4=".//div[@class='modal-header' and (contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\"))]/..";
    public static  String MODAL_BY_HEADER_TEMPLATE5=".//div[@class='modal-header' and (contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\") or contains(.,\"%s\"))]/..";

     public SelenideElement dialogElement;
    By dialogSelector=By.cssSelector(MODAL_CONTAINER_LOCATOR_STRING);
    public BaseDialog() {
        this.dialogElement = Selenide.$(dialogSelector);;
    }

    public BaseDialog(String title) {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, title)));
    }
    public void clickButton(String buttonText) {
        dialogElement.find(By.xpath(".//button[contains(.,'"+buttonText+"')]")).click();
    }
    public void clickButton(String buttonText, String buttonTextAlt) {
        dialogElement.find(By.xpath(".//button[(contains(.,'"+buttonText+"') or contains(.,'"+buttonTextAlt+"') )]")).click();
    }
        public String getTitle(){
       return dialogElement.find(By.cssSelector(MODAL_HEADER_LOCATOR_STRING)).getText();
    }
    public void close(){
        dialogElement.find(By.cssSelector("button.close")).click();
    }
}
