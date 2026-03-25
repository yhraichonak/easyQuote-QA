package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

import org.openqa.selenium.Keys;

public class CommonModule {

    public void fillInputElement(SelenideElement targetElement, String value) {
        if (value != null) {
            if (value.isEmpty()) {
                targetElement.shouldBe(Condition.visible);
                targetElement.val(" ");
                targetElement.sendKeys(Keys.BACK_SPACE);
            } else {
                targetElement.val(value);
            }
        }
    }
    
    public String getFieldText( String p_fieldName ) {
      return $( "[formcontrolname='" + p_fieldName + "']" ).val();
    }
}