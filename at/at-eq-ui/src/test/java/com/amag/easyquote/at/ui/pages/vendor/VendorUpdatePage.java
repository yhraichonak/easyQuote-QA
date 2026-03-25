package com.amag.easyquote.at.ui.pages.vendor;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.api.entities.Vendor;
import com.amag.easyquote.at.ui.modules.VendorInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;

public class VendorUpdatePage extends BasicPage {

  private VendorInfoModule m_vendorInfoModule = new VendorInfoModule();
  
  public static VendorUpdatePage getPage() {
    return getPage( VendorUpdatePage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-vendor-edit" ).shouldBe( Condition.visible );
  }
  
  public VendorUpdatePage updateVendorDetails( Vendor p_vendor ) {
    m_vendorInfoModule.fillVendorDetails( p_vendor );
    return this;
  }
  
  public VendorUpdatePage selectAllCountries() {
    m_vendorInfoModule.selectAllCountries();
    return this;
  }
  
  public VendorUpdatePage uploadImage( String p_imageName ) {
    m_vendorInfoModule.uploadImage( p_imageName );
    waitForSpinnerDisappears();
    return this;
  }

  public void doUpdate() {
    clickButton("[loc.COMMON.UPDATE]");
    VendorListPage.waitForLoaded();
  }
  
}
