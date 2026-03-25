package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.ui.modules.MappingQuoteTemplateField;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.HashMap;
import java.util.Map;

public interface CommonMappingStepPage  {
    default MappingQuoteTemplateField getQuoteTemplateFieldElement(SelenideElement container, String fieldName){
        return new MappingQuoteTemplateField(container, fieldName);
    }
    default MappingQuoteTemplateField getImportedDataHeader(SelenideElement container, String headerName){
        return new MappingQuoteTemplateField(container,headerName,true);
    }

    default void dragAndDropHeaderToTemplate(SelenideElement container, String mappingHeaderName, MappingQuoteTemplateField mappingTemplateFiels){
        WebElement mappingTemplateFieldWebelemnt=mappingTemplateFiels.element.getWrappedElement();
        WebElement headerWebelement = getImportedDataHeader(container, mappingHeaderName).element;
        new Actions(WebDriverRunner.driver().getWebDriver()).clickAndHold(headerWebelement).moveToElement(mappingTemplateFieldWebelemnt).build().perform();
        new Actions(WebDriverRunner.driver().getWebDriver()).clickAndHold(headerWebelement).moveToElement(mappingTemplateFieldWebelemnt).release().build().perform();
    }

    @Step
    default void fillMapping(SelenideElement container, HashMap<String, HashMap<String,String>> mappingValues) {
        for(Map.Entry<String, HashMap<String,String>> entry: mappingValues.entrySet()){
            Selenide.sleep(500);
            String mappingKey=entry.getKey();
            MappingQuoteTemplateField mappingTemplate=getQuoteTemplateFieldElement(container,mappingKey);
            String mappingHeader=entry.getValue().get("mappedHeader");
            if ((mappingHeader!=null) &&!mappingHeader.isEmpty()){
                if (mappingTemplate.isMapped()){
                    if (!mappingTemplate.getMappedHeader().startsWith(mappingHeader)){
                        mappingTemplate.clearMapping();
                        dragAndDropHeaderToTemplate(container,mappingHeader,mappingTemplate);
                        Selenide.sleep(500);
                    }
                } else{
                    dragAndDropHeaderToTemplate(container,mappingHeader,mappingTemplate);
                    Selenide.sleep(500);
                }
            }else{
                if (mappingTemplate.isMapped()) {
                    mappingTemplate.clearMapping();
                }
            }

            if (entry.getValue().get("makeEditable")!=null) mappingTemplate.setEditable(Boolean.parseBoolean(entry.getValue().get("makeEditable")));
            if (entry.getValue().get("defaultValue")!=null) mappingTemplate.setDefaultValue(Boolean.parseBoolean( entry.getValue().get("defaultValue")));
        }
    }
    @Step
    default void verifyMapping(SelenideElement container, HashMap<String, HashMap<String,String>> mappingValues) {
        for (Map.Entry<String, HashMap<String, String>> entry : mappingValues.entrySet()) {
            String mappingKey = entry.getKey();
            MappingQuoteTemplateField mappingTemplate = getQuoteTemplateFieldElement(container,mappingKey);
            if (entry.getValue().get("defaultValue")!=null){
                MatcherAssert.assertThat(entry.getValue().get("defaultValue"),
                        mappingTemplate.getElementCheckbox("Default value").isSelected() );
            }
            if (entry.getValue().get("makeEditable")!=null){
                MatcherAssert.assertThat("Make editable has wrong value for "+entry.getKey(), entry.getValue().get("makeEditable"),
                        Matchers.containsString(""+mappingTemplate.getElementCheckbox("Make editable").isSelected()));
            }
            if (entry.getValue().get("mappedHeader")==null) MatcherAssert.assertThat(mappingTemplate.getMappedHeader(),Matchers.emptyString());
            else MatcherAssert.assertThat(mappingTemplate.getMappedHeader(), Matchers.containsString(entry.getValue().get("mappedHeader")));
        }
    }

}
