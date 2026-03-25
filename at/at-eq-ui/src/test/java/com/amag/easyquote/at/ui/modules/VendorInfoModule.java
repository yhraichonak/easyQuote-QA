package com.amag.easyquote.at.ui.modules;

import static com.codeborne.selenide.Selenide.$;

import org.openqa.selenium.Keys;

import com.amag.easyquote.at.api.entities.Vendor;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class VendorInfoModule extends CommonModule {

  private final SelenideElement m_name = $( "input[formcontrolname='name']" );
  private final SelenideElement m_shortCode = $( "input[formcontrolname='short_code']" );
  private final SelenideElement m_image = $( "input[formcontrolname='logo']" );
  private final SelenideElement m_countries = $( "ng-select[formcontrolname='country_id']" );
  
  private final SelectModule m_countriesSelect = new SelectModule( m_countries );
  
  public void fillVendorDetails( Vendor p_vendor ) {
    fillInputElement( m_name, p_vendor.m_name );
    fillInputElement( m_shortCode, p_vendor.m_shortCode );
    if( p_vendor.m_countries != null ) {
      m_countriesSelect.selectMultipleValues( p_vendor.m_countries );
    }
  }
  
  public void uploadImage( String p_imageName ) {
    m_image.uploadFile( FileHelper.getResourceFile( "testdata/" + p_imageName ) );
  }
  
  public void selectAllCountries() {
    m_countriesSelect.clickArrow();
    BasicPage.clickButton( "[loc.VENDOR.SELECT_ALL]" );
    m_countriesSelect.clickArrow();
  }
  
}
