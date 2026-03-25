package com.amag.easyquote.at.ui.pages.country;

import static com.codeborne.selenide.Selenide.*;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

import io.qameta.allure.Step;

public class CountryAddPage extends BasicPage {

  private static final String URL = "/country/add";
  
  @Step("Open page")
  public static CountryAddPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static CountryAddPage getPage() {
    return getPage( CountryAddPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-country-add" ).shouldBe( Condition.visible );
  }
  
  public CountryAddPage fillCountryDetails( HashMap<String, String> p_itemDetails ) {
    new EntityInfoModule().fillEntityInfo( p_itemDetails );
    return this;
  }

  public void doSave() {
    clickButton(LocalizationHelper.getLocValue("COMMON.SAVE") );
    CountryListPage.waitForLoaded();
  }
  
  
}
