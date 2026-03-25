package com.amag.easyquote.at.ui.steps.ww;

import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.OpportunityUpdatePage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.When;

import java.util.HashMap;
import java.util.Map;

public class WWOpportunitySteps extends BaseSteps {

    @When("^UI: User verify that the opportunity has distributor$")
    public void verifyTheOpportunityHasDistributor(String attributesMapString) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(attributesMapString));
        TableModule suppliersTable = BasicPage.getPage(OpportunityUpdatePage.class).getDataTable(Selenide.$("app-supplier-grid"));
        Map<String, SelenideElement> targetRowValues = suppliersTable.getRowCellMapWithText(parameterMap.get(LocalizationHelper.getLocValue("OPP.SUPPLIER.CONTACT")).toString());
        for (String key : parameterMap.keySet()) {
            key=processParameter(key);
            SelenideElement cell=  targetRowValues.get(key);
            if (cell.findAll("input:not([role='combobox'])").isEmpty()) cell.shouldHave(Condition.text(parameterMap.get(key).toString()));
            else cell.find("input").shouldHave(Condition.value(parameterMap.get(key).toString()));
        }
    }
}
