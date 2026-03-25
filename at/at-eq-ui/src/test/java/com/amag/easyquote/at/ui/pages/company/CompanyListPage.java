package com.amag.easyquote.at.ui.pages.company;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CompanyListPage extends BasicPage {

  public static final String URL = "/company/list";

  
  public static CompanyListPage getPage() {
    return getPage( CompanyListPage.class, false );
  }
  
  @Step( "Open page" )
  public static CompanyListPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }

  public static void waitForLoaded() {
    $("app-company-list").shouldBe(Condition.visible);
  }
  
}
