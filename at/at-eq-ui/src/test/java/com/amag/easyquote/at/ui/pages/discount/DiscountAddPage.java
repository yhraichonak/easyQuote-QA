package com.amag.easyquote.at.ui.pages.discount;

import static com.codeborne.selenide.Selenide.$$;

import java.util.HashMap;

import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;

import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;

public class DiscountAddPage extends BasicPage {
  
  public static DiscountAddPage getPage() {
    return getPage( DiscountAddPage.class, false );
  }
  
  @Step( "Open page" )
  public static DiscountAddPage open( String p_discountType ) {
    Selenide.open( "/discount/" + p_discountType + "-add" );
    waitForLoaded();
    return getPage();
  }
  
  public static void waitForLoaded() {
    EntityInfoModule.waitForLoaded();
  }
  
  @Step( "Fill in discount info" )
  public DiscountAddPage fillDiscountInfo( HashMap<String, String> p_discountMap ) {
    new EntityInfoModule().fillEntityInfo( p_discountMap, "vendor" );
    return this;
  }
  
  public void doSave() {
    String [] urls= WebDriverRunner.url().split("/");
    clickButton(LocalizationHelper.getLocValue("COMMON.SAVE"));
    Selenide.sleep(1000);
    //DiscountListPage.open(urls[urls.length-1].replace("-add",""));
  }
}
