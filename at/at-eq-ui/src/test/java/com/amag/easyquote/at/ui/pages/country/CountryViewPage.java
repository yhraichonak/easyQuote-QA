package com.amag.easyquote.at.ui.pages.country;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.Assert.assertEquals;

import com.amag.easyquote.at.api.entities.Country;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;

public class CountryViewPage extends BasicPage {
  
  public static CountryViewPage getPage() {
    return getPage( CountryViewPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-country-view" ).shouldBe( Condition.visible );
  }
  
  public static void verifyCountry( Country p_country ) {
    assertEquals( getLabeledValue(LocalizationHelper.getLocValue("COUNTRY.NAME") ), p_country.m_name );
    assertEquals( getLabeledValue( LocalizationHelper.getLocValue("COUNTRY.ISO_CODE")), p_country.m_isoCode );
    assertEquals( getLabeledValue(LocalizationHelper.getLocValue("COUNTRY.DEFAULT_CURRENCY") ), p_country.m_defaultCurrency );
    assertEquals( getLabeledValue(LocalizationHelper.getLocValue("COUNTRY.CURRENCY_CODE")), p_country.m_currencyCode );
    assertEquals( getLabeledValue( LocalizationHelper.getLocValue("COUNTRY.CURRENCY_NAME")), p_country.m_currencyName );
    assertEquals( getLabeledValue( LocalizationHelper.getLocValue("COUNTRY.CURRENCY_SYMBOL")), p_country.m_currencySymbol );
  }
  
}
