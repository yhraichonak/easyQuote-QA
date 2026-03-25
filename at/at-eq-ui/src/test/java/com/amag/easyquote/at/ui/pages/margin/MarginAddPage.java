package com.amag.easyquote.at.ui.pages.margin;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;

import io.qameta.allure.Step;

public class MarginAddPage extends BasicPage {

  private static final String URL = "/margin/add";
  
  public static MarginAddPage getPage() {
    return getPage( MarginAddPage.class, false );
  }
  
  @Step( "Open page" )
  public static MarginAddPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static void waitForLoaded() {
    EntityInfoModule.waitForLoaded();
  }
  
  @Step( "Fill in margin info" )
  public MarginAddPage fillInMarginInfo( HashMap<String, String> p_marginMap ) {
    new EntityInfoModule().fillEntityInfo( p_marginMap, "vendor" );
    return this;
  }
  
  public void doSave() {
    clickButton(LocalizationHelper.getLocValue("COMMON.SAVE"));
    MarginListPage.waitForLoaded();
  }
  
}
