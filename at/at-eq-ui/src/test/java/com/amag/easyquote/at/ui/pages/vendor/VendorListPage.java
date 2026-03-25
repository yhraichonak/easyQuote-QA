package com.amag.easyquote.at.ui.pages.vendor;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class VendorListPage extends BasicPage {

  private static final String URL = "/vendor/list";

  public static VendorListPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static VendorListPage getPage() {
    return getPage( VendorListPage.class, false );
  }

  public static void waitForLoaded() {
    $( "app-vendor-list" ).shouldBe( Condition.visible );
  }
}
