package com.amag.easyquote.at.ui.pages.asset;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

import static com.codeborne.selenide.Selenide.$;

import org.openqa.selenium.By;

import com.amag.easyquote.at.ui.pages.BasicPage;

public class AssetListPage extends BasicPage{
  
  private static final String URL = "/assets/list";
  
  public static AssetListPage getPage() {
    return  getPage(AssetListPage.class,false);
  }
  
  public static AssetListPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }

  public static void waitForLoaded() {
    $("app-asset-list").shouldBe( Condition.visible );
  }
}
