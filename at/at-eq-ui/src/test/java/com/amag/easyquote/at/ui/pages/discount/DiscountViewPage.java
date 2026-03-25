package com.amag.easyquote.at.ui.pages.discount;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

import java.util.HashMap;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;

public class DiscountViewPage extends BasicPage {

  public static DiscountViewPage getPage() {
    return getPage( DiscountViewPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "div.card" ).shouldBe( Condition.visible );
  }
  
  public static void verifyValuesUnderBoldLabels( HashMap<String, String> p_labelsAndValues ) {
    ElementsCollection l_boldLabels = $$( ".form-group>label.col-form-label" );
    
    p_labelsAndValues.entrySet()
      .stream()
      .forEach( i -> l_boldLabels.findBy( Condition.text( i.getKey() ) ).parent().findAll(".col-form-label").last().shouldHave( Condition.text( i.getValue() ) ) );
  }
  
}
