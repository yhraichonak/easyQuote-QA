package com.amag.easyquote.at.ui.steps;

import java.util.HashMap;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Country;
import com.amag.easyquote.at.ui.pages.country.CountryAddPage;
import com.amag.easyquote.at.ui.pages.country.CountryListPage;
import com.amag.easyquote.at.ui.pages.country.CountryUpdatePage;
import com.amag.easyquote.at.ui.pages.country.CountryViewPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Selenide;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CountrySteps extends BaseSteps {

  private static final String DEFAULT_COUNTRY = "{"
      + "\"name\":\"at_country[INDEX]\","
      + "\"iso_3166_2\":\"Q0\","
      + "\"default_currency\":\"US Dollar - $\","
      + "\"currency_code\":\"atc\","
      + "\"currency_name\":\"at_currency[INDEX]\","
      + "\"currency_symbol\":\"$$$\""
      + "    }";
  
  @When( "^UI: User fills country details$" )
  public void fillCountryDetails( String p_countryDetails ) {
    CountryAddPage.open().fillCountryDetails( JSONHelper.buildItemMap( p_countryDetails, false ) );
  }
  
  @When( "^UI: User creates country$" )
  public void createCountry( String p_countryDetails ) {
    HashMap<String, String> l_countryMap = JSONHelper.buildItemMap( p_countryDetails, false );
    try {
      CountryAddPage.open().fillCountryDetails(l_countryMap).doSave();
    }finally {
      saveCurrentCountry( new Country( l_countryMap ) );
    }
  }
  
  @Given( "^UI: User creates default country$")
  public void createDefaultCountry() {
    createCountry( DEFAULT_COUNTRY );
  }
  
  @When( "^UI: User updates the country$" )
  public void updateCountry( String p_countryDetails ) {
    CountryListPage.getDataTable().clickRowMenu( getCurrentCountry().m_name, LocalizationHelper.getLocValue("COMMON.MODIFY"));
    
    HashMap<String, String> l_updateMap = JSONHelper.buildItemMap( p_countryDetails, false );
    CountryUpdatePage.getPage().updateCountryDetails( l_updateMap ).doUpdate();
    getCurrentCountry().initEntityFromMap( l_updateMap, false );
  }
  
  @When( "^UI: User updates the country form$" )
  public void updateCountryForm( String p_countryDetails ) {
    CountryListPage.getDataTable().clickRowMenu( getCurrentCountry().m_name, LocalizationHelper.getLocValue("COMMON.MODIFY") );
    CountryUpdatePage.getPage().updateCountryDetails( JSONHelper.buildItemMap( p_countryDetails, true ) );
  }
  
  @When( "^UI: User views the country(| in new page)$")
  public void viewCountry( String p_option ) {
    if( p_option.contains( "new page" ) ) {
      CountryListPage.getDataTable().clickRowMenu( getCurrentCountry().m_name, LocalizationHelper.getLocValue("COMMON.VIEW_TAB"));
      Selenide.switchTo().window( 1 );
    } else {
      CountryListPage.getDataTable().clickRowMenu( getCurrentCountry().m_name, LocalizationHelper.getLocValue("COMMON.VIEW") );
    }
  }
  
  @Then( "^UI: Verify the country on the view page$" )
  public void verifyOnViewPage() {
    CountryViewPage.waitForLoaded();
    CountryViewPage.verifyCountry( getCurrentCountry() );
  }
  
  @When( "^UI: User opens country list page$" )
  public void openCountyListPage() {
    CountryListPage.open();
  }
  
  private void saveCurrentCountry( Country p_country ) {
    addCurrentEntity( p_country.withId( EntityRESTHelper.getEntityByText( BasicEntity.BasicEntityTypeEnum.COUNTRY, p_country.m_name ).get( "id" ).toString() ) );
  }
  
}