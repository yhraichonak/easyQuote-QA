package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CreateWWQuoteCommonPage extends BasicPage {
    @Step
    public CreateWWQuoteCommonPage doSaveStage(String stageName) {
        stageName= CommonSteps.processParameter(stageName);
        try {
            $(By.xpath(".//button[contains(.,'"+ LocalizationHelper.getLocValue("COMMON.SAVE") +"')]")).scrollIntoView(false).click();
            $$("div.dropup a.dropdown-item").findBy(Condition.exactText(stageName)).click();
        }catch (Throwable t){
            Selenide.sleep(1000);
            $(By.xpath(".//button[contains(.,\""+LocalizationHelper.getLocValue("COMMON.SAVE_STAGE") +"\")]")).scrollIntoView(false).click();
            $$("div.dropup a.dropdown-item").findBy(Condition.exactText(stageName)).click();
        }
        return this;
    }
    @Step
    public SelenideElement doSaveStageButton() {
        return  $(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("COMMON.SAVE_STAGE")+"')]")).scrollIntoView(false);
    }

    @Step
    public CreateWWQuoteCommonPage openTopTab(String tabName) {
      $$("mat-tab-header div[role='tab']").findBy(Condition.text(CommonSteps.processParameter(tabName))).click();
      return this;
    }

}
