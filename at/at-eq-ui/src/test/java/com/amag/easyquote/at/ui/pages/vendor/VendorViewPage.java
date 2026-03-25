package com.amag.easyquote.at.ui.pages.vendor;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;

import com.amag.easyquote.at.ui.steps.CommonSteps;
import org.openqa.selenium.By;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Vendor;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

public class VendorViewPage extends BasicPage {
  
  public static VendorViewPage getPage() {
    return getPage( VendorViewPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-vendor-view" ).shouldBe( Condition.visible );
  }
  
  public static void verifyVendor( Vendor p_vendor ) {
    getLabeledElement(CommonSteps.processParameter("[loc.VENDOR.NAME]") ).shouldHave( Condition.text( p_vendor.m_name ) );
    getLabeledElement( CommonSteps.processParameter("[loc.VENDOR.SHORT_CODE]")).shouldHave( Condition.text( p_vendor.m_shortCode ) );
    verifyVendorCountries( p_vendor );
    verifyVendorLogo( p_vendor );
  }

  private static void verifyVendorLogo( Vendor p_vendor ) {
    HashMap l_currentVendorMap = EntityRESTHelper.getEntityByText( BasicEntity.BasicEntityTypeEnum.VENDOR, p_vendor.m_name );
    if( l_currentVendorMap.get( "image" ) != null ) {
      String l_imageId = (String)( (HashMap) l_currentVendorMap.get( "image" ) ).get( "imageable_id" );
      assertTrue( "Wrong image on the page", getLabeledElement( "Logo" ).getAttribute( "src" ).contains( l_imageId ) );
    } else {
      assertTrue( "Image placeholder isn't shown", getLabeledElement( "Logo" ).getAttribute( "src" ).contains( "placeholder-image.svg" ) );
    }
  }

  private static void verifyVendorCountries( Vendor p_vendor ) {
    if( p_vendor.m_countries != null ) {
      p_vendor.m_countries
        .stream()
        .forEach( i -> getLabeledElement( CommonSteps.processParameter("[loc.VENDOR.COUNTRIES]") ).shouldHave( Condition.text( i ) ) );
    } else {
      assertTrue( "Less than 200 countries are shown", getLabeledElement(CommonSteps.processParameter("[loc.VENDOR.COUNTRIES]")).findAll( "span" ).size() > 200 );
    }
  }
  
  private static SelenideElement getLabeledElement( String p_label ) {
    return $( By.xpath( "//label[contains(@class,'control-label') and contains(.,'" + p_label + "')]/parent::div/following-sibling::div//following-sibling::*[1]" ) );
  }
  
}
