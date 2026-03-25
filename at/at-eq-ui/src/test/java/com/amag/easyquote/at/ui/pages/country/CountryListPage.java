package com.amag.easyquote.at.ui.pages.country;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class CountryListPage extends BasicPage {
  
  private static final String URL = "/country/list";

  public static CountryListPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static CountryListPage getPage() {
    return getPage( CountryListPage.class, false );
  }

  public static void waitForLoaded() {
    $( "app-country-list" ).shouldBe( Condition.visible );
  }
}
