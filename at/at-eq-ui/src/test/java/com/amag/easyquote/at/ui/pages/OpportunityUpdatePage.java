package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.ui.modules.asset.AssetInfoModule;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.*;
public class OpportunityUpdatePage extends BasicPage{
    static public OpportunityUpdatePage getPage() {
        return  getPage(OpportunityUpdatePage.class,false);
    }
    static String url="/worldwide/update-opportunity/";
    @Step("Open page")
    static public OpportunityUpdatePage open(Opportunity opprtunity) {
        Selenide.open(url+opprtunity.id  );
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-update-opportunity").shouldBe(Condition.visible);
    }

    @Step
    public OpportunityUpdatePage fillAssetInfo(Asset asset) {
        new AssetInfoModule().fillAssetDetails(asset);
        return this;
     }
    public  void doUpdate() {
        clickButton("Update");
        waitForSpinnerDisappears();
    }

    public SelenideElement getPrimaryAccount() {
          return   $("app-primary-account");
    }
    public ElementsCollection getPrimaryAccountErrors() {
        return  $$("app-primary-account ~ .badge-danger");
    }

    public SelenideElement getPrimaryContact() {
        return   $("app-primary-account-contact");
    }
    public ElementsCollection getPrimaryAccountContactErrors() {
        return  $$("app-primary-account-contact ~ .badge-danger");
    }

    public SelenideElement getPrimaryAccountContact() {
        return   $("app-primary-account-contact");
    }
}
