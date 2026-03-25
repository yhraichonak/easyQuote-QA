package com.amag.easyquote.at.ui.pages.discount;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;

import com.amag.easyquote.at.utils.LocalizationHelper;
import io.qameta.allure.Step;

public class DiscountUpdatePage extends BasicPage {
  
  public static DiscountUpdatePage getPage() {
    return getPage( DiscountUpdatePage.class, false );
  }
  
  public static void waitForLoaded() {
    EntityInfoModule.waitForLoaded();
  }
  
  @Step( "Fill in discount info" )
  public DiscountUpdatePage fillDiscountInfo( HashMap<String, String> p_discountMap ) {
    new EntityInfoModule().fillEntityInfo( p_discountMap, "vendor" );
    return this;
  }
  
  public void doUpdate() {
    clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    DiscountListPage.waitForLoaded();
  }
  
}
