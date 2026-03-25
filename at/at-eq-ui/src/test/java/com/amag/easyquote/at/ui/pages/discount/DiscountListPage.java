package com.amag.easyquote.at.ui.pages.discount;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import io.qameta.allure.Step;

public class DiscountListPage extends BasicPage {

  public static final SelenideElement MENU_DIALOG = $( "div.mat-menu-content" );
  public static final SelenideElement DELETE_DIALOG = $( ".swal2-popup.swal2-modal" );
  public static final SelenideElement TABLE = $( "table.table" );
  
  public static DiscountListPage getPage() {
    return getPage( DiscountListPage.class, false );
  }
  
  @Step( "Open page" )
  public static DiscountListPage open( String p_discountType ) {
    Selenide.open( "/discount/" + p_discountType );
    waitForLoaded();
    return getPage();
  }

  public static void waitForLoaded() {
    TABLE.shouldBe( Condition.visible );
  }
  
}
