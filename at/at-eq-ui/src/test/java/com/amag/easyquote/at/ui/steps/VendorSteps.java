package com.amag.easyquote.at.ui.steps;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Vendor;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.asset.AssetListPage;
import com.amag.easyquote.at.ui.pages.vendor.VendorAddPage;
import com.amag.easyquote.at.ui.pages.vendor.VendorListPage;
import com.amag.easyquote.at.ui.pages.vendor.VendorUpdatePage;
import com.amag.easyquote.at.ui.pages.vendor.VendorViewPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Selenide;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VendorSteps extends BaseSteps {

  public static final String DEFAULT_VENDOR = "{"
      + "\"name\":\"at_vendor[UNIQUE]\","
      + "\"short_code\":\"V_[UNIQUE]\","
      + "\"countries\":[\"United Kingdom\", \"France\"]"
      + "}";
  
  @When( "^UI: User fills vendor details$" )
  public void fillVendorDetails( String p_vendorDetails ) {
    VendorAddPage.open().fillVendorDetails( new Vendor( JSONHelper.buildItemMap( p_vendorDetails, false ) ) );
  }
  
  @When( "^UI: User creates vendor '(.*)'$" )
  public void createVendor( String p_option, String p_vendorDetails ) {

      Vendor l_vendor = new Vendor(JSONHelper.buildItemMap(p_vendorDetails, false));
      VendorAddPage l_page = VendorAddPage.open().fillVendorDetails(l_vendor);
    try {
      if (p_option.contains("with all countries")) {
        l_page.selectAllCountries();
      }
      if (p_option.contains("with an image")) {
        l_page.uploadImage("asset_image.jpg");
      }
      l_page.doSave();
    }finally {
      saveCurrentVendor(l_vendor);
    }
  }
  
  @Given( "^UI: User creates default vendor$" )
  public void createDefaultVendor() {
    createVendor( "", DEFAULT_VENDOR );
  }
  
  @Then( "UI: Verify the vendor logo appears in the data table" )
  public void verifyVendorLogo() {
    assertTrue( "Image isn't shown in the data table",
      BasicPage.getPage( VendorListPage.class )
        .getDataTable()
        .getRowCellMapWithText( getCurrentVendor().m_name )
        .get( "Logo" )
        .find( "img.img-fluid" )
        .exists() );
  }
  
  @When( "^UI: User updates the vendor form$")
  public void updateVendorForm( String p_vendorDetails ) {
    VendorListPage.getDataTable().clickRowMenu( getCurrentVendor().m_name, "[loc.COMMON.MODIFY]" );
    VendorUpdatePage.getPage().updateVendorDetails( new Vendor( JSONHelper.buildItemMap( p_vendorDetails, true ) ) );
  }
  
  @When( "^UI: User updates the vendor '(.*)'$" )
  public void updateVendor( String p_option, String p_vendorDetails ) {
    VendorListPage.getDataTable().clickRowMenu( getCurrentVendor().m_name, "[loc.COMMON.MODIFY]" );
    
    Vendor l_updatedVendor = getCurrentVendor().initEntityFromMap( JSONHelper.buildItemMap( p_vendorDetails, false ), false );
    VendorUpdatePage l_page = VendorUpdatePage.getPage().updateVendorDetails( l_updatedVendor );
    
    if( p_option.contains( "with all countries" ) ) {
      l_page.selectAllCountries();
    }
    if( p_option.contains( "with an image" ) ) {
      l_page.uploadImage( "australian_asset_image.jpg" );
    }
    l_page.doUpdate();
  }
  
  @Given( "^Save the vendor image as '(.*)'$" )
  public void saveImageBytes( String p_fileName ) {
    saveFile( p_fileName, getBytesByUrl( getVendorImageUrl( getCurrentVendor() ) ) );
  }
  
  @When( "^UI: User views vendor(| in new page)$" )
  public void viewVendor( String p_option ) {
    if( p_option.contains( "new page" ) ) {
      AssetListPage.getDataTable().clickRowMenu( getCurrentVendor().m_name, LocalizationHelper.getLocValue("COMMON.VIEW_TAB") );
      CommonSteps.switchToNEwTab();
    } else {
      AssetListPage.getDataTable().clickRowMenu( getCurrentVendor().m_name, LocalizationHelper.getLocValue("COMMON.VIEW") );
    }
  }
  
  @Then( "^UI: Verify vendor on view page$" )
  public void verifyVendorOnViewPage() {
    VendorViewPage.waitForLoaded();
    VendorViewPage.verifyVendor( getCurrentVendor() );
  }
  
  @When( "^UI: User opens vendor list page$" )
  public void openVendorListPage() {
    VendorListPage.open().waitForLoaded();
  }
  
  private void saveCurrentVendor( Vendor l_vendor ) {
    addCurrentEntity( l_vendor.withId( EntityRESTHelper.getEntityByText( BasicEntity.BasicEntityTypeEnum.VENDOR, l_vendor.m_name ).get( "id" ).toString() ) );
  }
  
  private String getVendorImageUrl( Vendor p_currentVendor ) {
    return PropertiesHelper.getPropValue( PropertiesHelper.BASE_STORAGE_URL_PROP_NAME ) 
        + ( (HashMap) EntityRESTHelper.getEntityByText( p_currentVendor.entityType, p_currentVendor.m_name ).get( "image" ) ).get( "original" );
  }
  
  private byte[] getBytesByUrl( String p_url ) {
    return given()
        .get( p_url )
        .body()
        .asByteArray();
  }
  
}
