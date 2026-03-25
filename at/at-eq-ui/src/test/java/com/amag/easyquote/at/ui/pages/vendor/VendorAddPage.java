package com.amag.easyquote.at.ui.pages.vendor;

import static com.codeborne.selenide.Selenide.*;

import com.amag.easyquote.at.api.entities.Vendor;
import com.amag.easyquote.at.ui.modules.VendorInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

import io.qameta.allure.Step;

public class VendorAddPage extends BasicPage {

  private static final String URL = "/vendor/add";
  
  private VendorInfoModule m_vendorInfoModule = new VendorInfoModule();
  
  @Step("Open page")
  public static VendorAddPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static VendorAddPage getPage() {
    return getPage( VendorAddPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "app-vendor-add" ).shouldBe( Condition.visible );
  }
  
  public VendorAddPage fillVendorDetails( Vendor p_vendor ) {
    m_vendorInfoModule.fillVendorDetails( p_vendor );
    return this;
  }
  
  public VendorAddPage selectAllCountries() {
    m_vendorInfoModule.selectAllCountries();
    return this;
  }
  
  public VendorAddPage uploadImage( String p_imageName ) {
    m_vendorInfoModule.uploadImage( p_imageName );
    waitForSpinnerDisappears();
    return this;
  }

  public void doSave() {
    clickButton("[loc.COMMON.SAVE]");
    VendorListPage.waitForLoaded();
  } 
  
}
