package com.amag.easyquote.at.ui.modules;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class EntityInfoModule {
  
  private Map<String, SelenideElement> m_elements = new HashMap<>();
  
  public EntityInfoModule() {
    waitForLoaded();
    $$( "input.form-control, select.form-control, ng-select " )
      .stream()
      .forEach( i -> m_elements.put( i.getAttribute( "formcontrolname" ).replace( "_id", "" ), i ) );
  }
  
  public static void waitForLoaded() {
    $( "form.form-horizontal" ).shouldBe( Condition.visible );
  }
  
  /**
   * Fill in form on the page
   * 
   * @param p_entityMap fields and values to input
   * @param p_dependantParameters array of fields that have to be inputed after the others due to ajax page update
   */
  public void fillEntityInfo( HashMap<String, String> p_entityMap, String... p_dependantParameters ) {
    fillParameters( p_entityMap );
    Selenide.sleep( 1000 );
    fillDependantParameters( p_entityMap, p_dependantParameters );
  }

  public void verifyForm( HashMap<String, String> p_entityMap ) { 
    p_entityMap.entrySet()
      .stream()
      .forEach( i -> m_elements.get( i.getKey() ).shouldHave( Condition.or( "text or value", Condition.text( i.getValue() ), Condition.value( i.getValue() ) ) ) );
  }
  
  public void clearEmptyFields( HashMap<String, String> p_entityMap ) {
    p_entityMap.entrySet()
      .stream()
      .filter( i -> i.getValue().isEmpty() )
      .forEach( j -> clearField( j.getKey() ) );
  }
  
  public void clearField( String p_filedName ) {
    BasicPage.fillInputElement( m_elements.get( p_filedName ), "" );
  }
  
  private void fillParameters( HashMap<String, String> p_entityMap ) {
    p_entityMap.entrySet()
      .stream()
      .forEach( i -> {
        if( isValidValue( i.getValue() ) ) {
          fillElementFromMap( i );
        }
      } );
  }
  
  private void fillDependantParameters( HashMap<String, String> p_entityMap, String... p_dependantParameters ) {
    if( p_dependantParameters.length == 0 ) {
      return;
    }
    HashMap<String, String> l_mapOfDependantParameters = new HashMap<>();
    Arrays.stream( p_dependantParameters )
      .forEach( i -> l_mapOfDependantParameters.put( i, p_entityMap.get( i ) ) );
    fillParameters( l_mapOfDependantParameters );
  }

  private void fillElementFromMap( Entry<String, String> p_elementUpdate ) {
    SelenideElement l_element = m_elements.get( p_elementUpdate.getKey() );
    if (l_element.getTagName().equalsIgnoreCase("ng-select")) {
      new SelectModule(l_element).selectValue(p_elementUpdate.getValue());
    } else {
      switch (l_element.getAttribute("type")) {
        case "text":
          l_element.val(p_elementUpdate.getValue());
          break;
        case "select-one":
          if (l_element.getAttribute("innerHTML").contains(p_elementUpdate.getValue().toLowerCase())) {
           String actualValue=l_element.findAll("option").stream().filter(it->it.getText().toLowerCase().contains(p_elementUpdate.getValue().toLowerCase())).findFirst().get().getAttribute("text");
            l_element.selectOption(actualValue);}
          else l_element.selectOption(p_elementUpdate.getValue());
          break;

        default:
          throw new RuntimeException("Unexpected type of input element");
      }
    }
    
  }
  
  private boolean isValidValue( String p_value ) {
    return p_value != null && !p_value.isEmpty();
  }
  
}
