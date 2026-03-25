package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class CheckboxElement
{
    public static By CHECKBOX_SELECTOR=By.xpath(".//span[contains(@class,'MuiCheckbox-root')]");
    public CheckboxElement(SelenideElement elem) {
        this.element = elem;
    }
    public SelenideElement element;


    public static CheckboxElement finCheckboxByLabel(SelenideElement container, String label) {
       SelenideElement targetElement= container.$$(CHECKBOX_SELECTOR).stream().filter(it->it.parent().getText().split("\n")[0].equalsIgnoreCase(label))
                .findFirst().orElse(null);
       if (targetElement==null){
           throw new AssertionError("Unable to find checkbox by label "+label);
       }
       return new CheckboxElement(targetElement);
    }

    public void setSelected(boolean isSelected) {
        SelenideElement inputElement=element.find(By.tagName("input"));
        if (inputElement.isSelected()!=isSelected){
            inputElement.click();
        }
    }

}



