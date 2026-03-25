package com.amag.easyquote.at.ui.steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.HashMap;
import java.util.Map;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.amag.easyquote.at.api.steps.BaseSteps;
import com.amag.easyquote.at.api.entities.Margin;
import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.margin.MarginAddPage;
import com.amag.easyquote.at.ui.pages.margin.MarginListPage;
import com.amag.easyquote.at.ui.pages.margin.MarginUpdatePage;
import com.amag.easyquote.at.ui.pages.margin.MarginViewPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MarginSteps extends BaseSteps {

  private final static String DEFAULT_MARGIN_VAlUE = "99";
  private final static String DEFAULT_MARGIN_QUOTE_TYPE = "New";
  private final static String DEFAULT_MARGIN_COUNTRY = "United Kingdom";
  private final static String DEFAULT_MARGIN_VENDOR = "Cisco";
  private final static String DEFAULT_MARGIN = ""
      + "{"
      + "\"value\": \"" + DEFAULT_MARGIN_VAlUE + "\", "
      + "\"quote_type\":\"" + DEFAULT_MARGIN_QUOTE_TYPE + "\", "
      + "\"country\":\"" + DEFAULT_MARGIN_COUNTRY + "\", "
      + "\"vendor\": \"" + DEFAULT_MARGIN_VENDOR + "\""
      + "}";

  @When( "^UI: User creates margin$" )
  public void userCreatesMargin( String p_marginParameters ) {
    try {
      userFillsMarginForm(p_marginParameters).doSave();
    }finally {
      Margin l_margin = new Margin(buildMarginMapWithDefaulValues(p_marginParameters));
      addCurrentEntity(l_margin.withId(getMarginIdFromEndpoint(l_margin)));
    }
  }
  
  @When( "^UI: User fills in margin form$")
  public MarginAddPage userFillsMarginForm( String p_marginParameters ) {
    return MarginAddPage.open().fillInMarginInfo( buildMarginMap( p_marginParameters ) );
  }
  
  @Then( "^UI: Verify the margin in the form$" )
  public void verifyForm( String p_marginParameters ) {
    new EntityInfoModule().verifyForm( buildMarginMapWithDefaulValues( p_marginParameters ) );
  }
  
  @Then( "^UI: Verify the margin(| is absent) in the table$" )
  public void verifyMargin( String p_condition ) {
    MarginListPage.waitForLoaded();
    
    Map<String, SelenideElement> l_tableRow = MarginListPage
        .getDataTable()
        .getRowCellMapWithText( getSearchValue() );
    
    if( !p_condition.contains( "absent" ) ) {
      assertEquals( l_tableRow.get(LocalizationHelper.getLocValue("MARGIN.TYPE")).text(), getCurrentMargin().getQuoteType() );
      assertEquals( l_tableRow.get( LocalizationHelper.getLocValue("MARGIN.COUNTRY") ).text(), getCurrentMargin().getCountry() );
      assertEquals( l_tableRow.get( LocalizationHelper.getLocValue("MARGIN.VENDOR")).text(), getCurrentMargin().getVendor() );
      l_tableRow.get( LocalizationHelper.getLocValue("MARGIN.MARGIN")).shouldHave(Condition.text(getCurrentMargin().getValue()));
    } else {
      assertNull( l_tableRow );
    }
  }
  
  @Given( "^UI: User creates default margin$" )
  public void userCreatesDefaultMargin() {
    userCreatesMargin( DEFAULT_MARGIN );
  }
  
  @When( "^UI: User opens margin update page$" )
  public void openUpdatePage() {
    MarginListPage.getDataTable().clickRowMenu( getCurrentMargin().getValue(), LocalizationHelper.getLocValue("COMMON.MODIFY") );
    MarginUpdatePage.waitForLoaded();
  }
  
  @When( "^UI: User updates margin with '(.*)'$" )
  public void updateMargin( String p_updateParameter ) {
    try {
      updateForm(p_updateParameter).doUpdate();
    }
    finally {
      HashMap<String, String> l_updateMap = JSONHelper.parseJsonStringToMap(processParameter(p_updateParameter));
      getCurrentMargin().initEntityFromMap(l_updateMap, false);
    }
  }
  
  @When( "^UI: User updates margin form with '(.*)'$" )
  public MarginUpdatePage updateForm( String p_updateParameter ) { 
    return MarginUpdatePage.getPage().fillInMarginInfo( buildMarginMap( p_updateParameter ) );
  }
  
  @When( "^UI: User deletes margin$" )
  public void deleteMargin() {
    TableModule l_table = MarginListPage.getDataTable();
    
    l_table.getTableRowMenuButton( l_table.findRowElementWithText( getCurrentMargin().getValue() ) ).click();
    MarginListPage.clickButton( MarginListPage.MENU_DIALOG, LocalizationHelper.getLocValue("COMMON.DELETE") );
    MarginListPage.clickButton( MarginListPage.DELETE_DIALOG, LocalizationHelper.getLocValue("COMMON.YES") );
    Selenide.sleep( 1000 );
  }
  
  @When( "^UI: User views the margin(| in new page)$" )
  public void openViewMarginPage( String p_condition ) {
    if( p_condition.contains( "new page" ) ) {
      MarginListPage.getDataTable().clickRowMenu( getCurrentMargin().getValue(), LocalizationHelper.getLocValue("COMMON.VIEW_TAB") );
      BasicPage.getPage().switchToNewTab();
    } else {
      MarginListPage.getDataTable().clickRowMenu( getCurrentMargin().getValue(), LocalizationHelper.getLocValue("COMMON.VIEW") );
    }
    MarginViewPage.waitForLoaded();
  }
  
  @Then( "^UI: Verify margin on view page$" )
  public void verifyMarginView( String p_viewLabels ) {
    HashMap<String, String> l_viewLabels = JSONHelper.parseJsonStringToMap( processParameter( p_viewLabels ) );
    MarginViewPage.verifyValuesUnderBoldLabels( l_viewLabels );
  }
  
  @Then( "^UI: User closes the new page$" )
  public void closeCurrentPage() {
    Selenide.closeWindow();
    Selenide.switchTo().window( 0 );
  }
  
  private HashMap<String, String> buildMarginMap( String p_marginParameters ) {
    return JSONHelper.parseJsonStringToMap( processParameter( p_marginParameters ) );
  }
  
  private HashMap<String, String> buildMarginMapWithDefaulValues( String p_marginParameters ) {
    HashMap<String, String> l_marginMap = JSONHelper.parseJsonStringToMap( processParameter( p_marginParameters ) );
    
    if( !isValidValue( l_marginMap.get( "quote_type" ) ) ) {
      l_marginMap.put( "quote_type", DEFAULT_MARGIN_QUOTE_TYPE );
    }
    if( !isValidValue( l_marginMap.get( "country" ) ) ) {
      l_marginMap.put( "country", DEFAULT_MARGIN_COUNTRY );
    }
    if( !isValidValue( l_marginMap.get( "vendor" ) ) ) {
      l_marginMap.put( "vendor", DEFAULT_MARGIN_VENDOR );
    }
    
    return l_marginMap;
  }
  
  private String getMarginIdFromEndpoint( Margin l_margin ) {
    return EntityRESTHelper.getEntityByText( l_margin.entityType, l_margin.getValue() ).get( "id" ).toString();
  }
  
  private String getSearchValue() {
    return currentMargins.get().size() > 0 
        ? getCurrentMargin().getValue() 
        : DEFAULT_MARGIN_VAlUE;
  }
  
  private boolean isValidValue( String p_value ) {
    return p_value != null && !p_value.isEmpty();
  }
  
}
