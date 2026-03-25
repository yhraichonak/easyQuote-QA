package com.amag.easyquote.at.ui.modules;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.util.List;
import java.util.stream.Collectors;

public class SelectModule
{

    public SelectModule(SelenideElement selectElement) {
        this.selectElement = selectElement;
    }
    public SelenideElement selectElement;

    public void scrollDropdown() {
        Selenide.executeJavaScript("window.scrollTo(0,0);window.scrollTo(0,0);");
        Selenide.sleep(500);
    }

    public String getValue() {
      return selectElement.getText();
    }
    public void selectValue(String value) {
        if (!selectElement.find(".ng-value").getText().equalsIgnoreCase(value)) {
            selectElement.click();
            Selenide.$$(".ng-dropdown-panel .ng-option").findBy(Condition.text(value)).click();
        }
    }
    
    public void selectMultipleValues( List<String> p_valuesToSelect ) {
      ElementsCollection l_selected = selectElement.findAll( ".ng-value-container .ng-value" );

      if( !l_selected.isEmpty() ) {
        unselectUnwanted( getUnwanted( l_selected, p_valuesToSelect ) );
        excludeAlreadySelected( l_selected, p_valuesToSelect );
      }
      selectValues( p_valuesToSelect );
    }
    
    public void clickArrow() {
      Selenide.$( "span.ng-arrow-wrapper " ).click();
    }

    private List<SelenideElement> getUnwanted( ElementsCollection p_selectedValues, List<String> p_wantedValues ) {
      return p_selectedValues
          .stream()
          .filter( i -> !p_wantedValues.contains( i.find( "span.ng-value-label" ).text() ) )
          .collect( Collectors.toList() );
    }
    
    private void unselectUnwanted( List<SelenideElement> p_unwantedValues ) {
      p_unwantedValues
        .stream()
        .forEach( i -> i.find( "span.ng-value-icon" ).click() );
    }
    
    private void excludeAlreadySelected( ElementsCollection p_selected, List<String> p_valuesToSelect ) {
      p_valuesToSelect.removeIf( i -> {
        for( SelenideElement l_selectedElement : p_selected ) {
          if( l_selectedElement.has( Condition.text( i ) ) ) {
            return true;
          }
        }
        return false;
      } );
    }
    
    private void selectValues( List<String> p_valuesToSelect ) {
      if( p_valuesToSelect.isEmpty() ) {
        return;
      }
      clickArrow();
      ElementsCollection l_availableValues = Selenide.$$( ".ng-dropdown-panel .ng-option:not([aria-selected])" );
      p_valuesToSelect
        .stream()
        .forEach( i -> l_availableValues.findBy( Condition.text( i ) ).click() );
      clickArrow();
    }
    
}



