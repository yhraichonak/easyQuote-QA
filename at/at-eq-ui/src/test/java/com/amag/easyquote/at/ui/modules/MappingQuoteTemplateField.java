package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MappingQuoteTemplateField {
    private static final Logger logger = LoggerFactory.getLogger(MappingQuoteTemplateField.class);
    public static String TEMPLATE_ELEMENT_SELECTOR = "//div[contains(@class,'cdk-drop-list')]//div[contains(@class,'example-box') and contains(.,'%s')]";

    public SelenideElement element;
    public String elementTitle;
    public MappingQuoteTemplateField(SelenideElement container, String elementTitle) {
        element= (container==null)?
                Selenide.$$(By.xpath(String.format(TEMPLATE_ELEMENT_SELECTOR,elementTitle))).first():
                container.$$(By.xpath(String.format("."+TEMPLATE_ELEMENT_SELECTOR,elementTitle))).first();
    }

    public MappingQuoteTemplateField(SelenideElement container,String elementTitle, boolean isHeader) {
        this.elementTitle=elementTitle;
       ElementsCollection targetElements=((container==null)?
                Selenide.$$(By.xpath(String.format(TEMPLATE_ELEMENT_SELECTOR,elementTitle))):
                container.$$(By.xpath(String.format("."+TEMPLATE_ELEMENT_SELECTOR,elementTitle))));
        element= targetElements.get((isHeader&&targetElements.size()>1)?1:0);
    }

    public MappingQuoteTemplateField(SelenideElement containerElement) {
        element = containerElement;
    }

    public SelenideElement getElementDragContainer() {
        return element.find("div.cdk-drag");
    }

    public SelenideElement getElementCheckbox(String checkboxTitle) {
        String altTitle= checkboxTitle.toLowerCase().contains("edit")?
                LocalizationHelper.getLocValue("MAPPING_EXTRA.EDITABLE"):
                LocalizationHelper.getLocValue("MAPPING_EXTRA.DEFAULT");
        ElementsCollection checkboxes=
                   element.findAll(By.xpath(".//label[contains(.,'"+checkboxTitle+"')] | .//label[contains(.,'"+altTitle+"')]"));
        return (checkboxes.size()==0)?null:checkboxes.first().preceding(0);
    }

    public MappingQuoteTemplateField setEditable(Boolean isEditable){
        if (isEditable!=null) {
            getElementCheckbox("Make editable").setSelected(isEditable);
        }
        return  this;
    }

    public MappingQuoteTemplateField setDefaultValue(Boolean isDefaultValue) {
        if (isDefaultValue != null) {
            SelenideElement checkboxElement = getElementCheckbox("Default value");
            if (checkboxElement != null) checkboxElement.setSelected(isDefaultValue);
            else logger.warn("[Default value] is not defined for the field " + elementTitle);
        }
        return this;
    }

    public SelenideElement getElementValidationBadge() {
        return element.find("div.badge-danger");
    }
    public boolean isMapped() {
        return element.findAll(".container-box-dnd").size()>0;
    }
    public void clearMapping() {
         element.find(".fa-remove").click();
    }
    public String getMappedHeader() {
        ElementsCollection dndContainerCollection=element.findAll(".container-box-dnd");
        return dndContainerCollection.isEmpty()?"":dndContainerCollection.get(0).getText();
    }
}