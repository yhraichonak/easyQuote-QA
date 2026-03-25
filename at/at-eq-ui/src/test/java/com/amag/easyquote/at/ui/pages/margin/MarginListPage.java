package com.amag.easyquote.at.ui.pages.margin;

import static com.codeborne.selenide.Selenide.$;

import java.time.Duration;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import io.qameta.allure.Step;

public class MarginListPage extends BasicPage {

  public static final String URL = "/margin/list";
  public static final SelenideElement MENU_DIALOG = $( "div.mat-menu-content" );
  public static final SelenideElement DELETE_DIALOG = $( ".swal2-popup.swal2-modal" );
  public static final SelenideElement TABLE = $( "table.table" );
  
  public static MarginListPage getPage() {
    return getPage( MarginListPage.class, false );
  }
  
  @Step( "Open page" )
  public static MarginListPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }

  public static void waitForLoaded() {
    TABLE.shouldBe( Condition.visible );
  }
  
}
