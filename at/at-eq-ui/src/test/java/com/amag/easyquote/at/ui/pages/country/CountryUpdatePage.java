package com.amag.easyquote.at.ui.pages.country;

import static com.codeborne.selenide.Selenide.$;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;

public class CountryUpdatePage extends BasicPage {
  
  public static CountryUpdatePage getPage() {
    return getPage( CountryUpdatePage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-country-modify" ).shouldBe( Condition.visible );
  }
  
  public CountryUpdatePage updateCountryDetails( HashMap<String, String> p_itemDetails ) {
    EntityInfoModule l_infoModule = new EntityInfoModule();
    l_infoModule.fillEntityInfo( p_itemDetails );
    l_infoModule.clearEmptyFields( p_itemDetails );
    return this;
  }

  public void doUpdate() {
    clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE") );
    CountryListPage.waitForLoaded();
  }
  
}
