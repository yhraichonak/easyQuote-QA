package com.amag.easyquote.at.ui.pages.worldwide.quotes.contract;

import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.Assert;

import static com.codeborne.selenide.Selenide.$$;

public class CreateWWContractQuoteCommonPage extends CreateWWQuoteCommonPage {
    @Step
    public SelenideElement getSupplierDetailsPanel(String supplierTitle) {
        return $$("mat-accordion mat-expansion-panel-header").findBy(Condition.text(supplierTitle)).parent();
    }
    @Step
    public SelenideElement getSupplierDetailsPanelDescription(String supplierTitle) {
        return getSupplierDetailsPanel(supplierTitle).find("mat-panel-description");
    }
    @Step
    public SelenideElement expandSupplierDetails(String supplierTitle) {
        SelenideElement supplierDetailsContainer = getSupplierDetailsPanel(supplierTitle);
        if (!supplierDetailsContainer.getAttribute("class").contains("expanded")) {
             try {
                 supplierDetailsContainer.scrollIntoView(false);
                 Selenide.sleep(500);
                 supplierDetailsContainer.click();
                 Assert.assertTrue(supplierDetailsContainer.getAttribute("class").contains("expanded"));
             }catch (Throwable t){
                 Selenide.sleep(1000);
                 supplierDetailsContainer.click();
            }
            supplierDetailsContainer.shouldHave(Condition.attributeMatching("class", ".*expanded.*"));
            Selenide.sleep(500);
        }
        return supplierDetailsContainer;
    }
}
