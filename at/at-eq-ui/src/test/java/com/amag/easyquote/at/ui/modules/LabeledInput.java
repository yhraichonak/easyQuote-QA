package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static  com.codeborne.selenide.Selenide.*;
public class LabeledInput
{

    public LabeledInput(String  elementLabel) {
        if (elementLabel.startsWith("contains:")){
            elementContainer= $(By.xpath("//label[contains(.,\""+elementLabel.replace("contains:","")+"\")]/.."));
        }else if(elementLabel.startsWith("matches:")){
            elementContainer= $$("label").find(Condition.matchText(elementLabel.replace("matches:",""))).parent();
        }
        else{
            elementContainer= $(By.xpath("//label[.=\""+elementLabel+"\"]/.."));
        }

    }
    public SelenideElement elementContainer;

    public SelenideElement getValueElement() {
       return elementContainer.find(".ng-value,input");
    }
}