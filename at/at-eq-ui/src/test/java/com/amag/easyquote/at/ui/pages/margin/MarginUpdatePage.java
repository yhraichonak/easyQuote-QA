package com.amag.easyquote.at.ui.pages.margin;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;

import com.amag.easyquote.at.utils.LocalizationHelper;
import io.qameta.allure.Step;

public class MarginUpdatePage extends BasicPage {
  
  public static MarginUpdatePage getPage() {
    return getPage( MarginUpdatePage.class, false );
  }
  
  public static void waitForLoaded() {
    EntityInfoModule.waitForLoaded();
  }
  
  @Step( "Fill in margin info" )
  public MarginUpdatePage fillInMarginInfo( HashMap<String, String> p_marginMap ) {
    new EntityInfoModule().fillEntityInfo( p_marginMap, "vendor" );
    return this;
  }
  
  public void doUpdate() {
    clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    waitForSpinnerDisappears();
  }
  
}
