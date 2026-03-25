package com.amag.easyquote.at.ui.pages.margin;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;

public class MarginViewPage extends BasicPage {

  public static MarginViewPage getPage() {
    return getPage( MarginViewPage.class, false );
  }
  
  public static void waitForLoaded() {
    $( "div.card" ).shouldBe( Condition.visible );
  }
  
  public static void verifyValuesUnderBoldLabels( HashMap<String, String> p_labelsAndValues ) {
    ElementsCollection l_boldLabels = $$( "label.control-label,label[for='value']" );
    
    for( Map.Entry<String, String> i : p_labelsAndValues.entrySet() ) {
      l_boldLabels.findBy( Condition.text( i.getKey() ) ).ancestor(".row").findAll(".col-form-label").last().shouldHave( Condition.text( i.getValue() ) );
    }
  }
  
}
