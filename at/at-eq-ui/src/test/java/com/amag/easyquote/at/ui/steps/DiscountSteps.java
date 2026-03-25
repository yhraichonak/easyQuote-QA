package com.amag.easyquote.at.ui.steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.HashMap;
import java.util.Map;

import com.amag.easyquote.at.api.entities.BasicEntity.BasicEntityTypeEnum;
import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.api.entities.discounts.Discount.DiscountTypeEnum;
import com.amag.easyquote.at.api.entities.discounts.MultiYear;
import com.amag.easyquote.at.api.entities.discounts.PrePay;
import com.amag.easyquote.at.api.entities.discounts.Promotion;
import com.amag.easyquote.at.api.entities.discounts.SND;
import com.amag.easyquote.at.ui.modules.EntityInfoModule;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.discount.DiscountAddPage;
import com.amag.easyquote.at.ui.pages.discount.DiscountListPage;
import com.amag.easyquote.at.ui.pages.discount.DiscountUpdatePage;
import com.amag.easyquote.at.ui.pages.discount.DiscountViewPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;

public class DiscountSteps extends BaseSteps {
  
  private final static String DEFAULT_NAME = "at_discount[INDEX]";
  private final static String DEFAULT_VALUE = "99";
  private final static String DEFAULT_COUNTRY = "United Kingdom";
  private final static String DEFAULT_VENDOR = "Cisco";
  private final static String DEFAULT_MINIMUM_LIMIT = "99999";
  private final static String DEFAULT_DURATION = "3 "+LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.YEARS");
   
  public static final String DEFAULT_SND_DISCOUNT = ""
      + "{"
      + "\"name\": \"" + DEFAULT_NAME + "\", "
      + "\"value\":\"" + DEFAULT_VALUE + "\", "
      + "\"country\":\"" + DEFAULT_COUNTRY + "\", "
      + "\"vendor\": \"" + DEFAULT_VENDOR + "\""
      + "}";
  
  public static final String DEFAULT_PROMOTION_DISCOUNT = ""
      + "{"
      + "\"name\": \"" + DEFAULT_NAME + "\", "
      + "\"value\":\"" + DEFAULT_VALUE + "\", "
      + "\"country\":\"" + DEFAULT_COUNTRY + "\", "
      + "\"vendor\": \"" + DEFAULT_VENDOR + "\", "
      + "\"minimum_limit\": \"" + DEFAULT_MINIMUM_LIMIT + "\""
      + "}";
  
  public static final String DEFAULT_PREPAY_DISCOUNT = ""
      + "{"
      + "\"name\": \"" + DEFAULT_NAME + "\", "
      + "\"value\":\"" + DEFAULT_VALUE + "\", "
      + "\"country\":\"" + DEFAULT_COUNTRY + "\", "
      + "\"vendor\": \"" + DEFAULT_VENDOR + "\", "
      + "\"duration\": \"" + DEFAULT_DURATION + "\""
      + "}";
  
  public static final String DEFAULT_MULTIYEAR_DISCOUNT = ""
      + "{"
      + "\"name\": \"" + DEFAULT_NAME + "\", "
      + "\"value\":\"" + DEFAULT_VALUE + "\", "
      + "\"country\":\"" + DEFAULT_COUNTRY + "\", "
      + "\"vendor\": \"" + DEFAULT_VENDOR + "\", "
      + "\"duration\": \"" + DEFAULT_DURATION + "\""
      + "}";

  @When( "^UI: User fills in (snd|promotion|prepay|multiyear) discount form$" )
  public DiscountAddPage fillDiscountForm( String p_discountType, String p_discountParameters ) {
    return DiscountAddPage.open( p_discountType ).fillDiscountInfo( buildDiscountMap( p_discountParameters ) );
  }
  
  @When( "^UI: User creates (snd|promotion|prepay|multiyear) discount$" )
  public void createDiscount( String p_discountType, String p_discountParameters ) {
    fillDiscountForm( p_discountType, p_discountParameters ).doSave();
    
    Discount l_discount = getDiscount( p_discountType, p_discountParameters );
    addCurrentEntity( l_discount.withId( getDiscountIdFromEndpoint( l_discount ) ) );
  }
  
  @Then( "^UI: Verify the (snd|promotion|prepay|multiyear) discount(| is absent) in the table$" )
  public void verifyDiscountInTable( String p_discountType, String p_condition ) {
    DiscountListPage.waitForLoaded();
    
    Map<String, SelenideElement> l_tableRow = DiscountListPage.getDataTable().getRowCellMapWithText( getSearchValue() );
    
    if( p_condition.contains( "absent" ) ) {
      assertNull( l_tableRow );
    } else {
      verifyDiscount( Discount.DiscountTypeEnum.getEnum( p_discountType ), l_tableRow );
    }
  }
  
  @Given( "^UI: User creates default (snd|promotion|prepay|multiyear) discount$" )
  public void createDefaultDiscount( String p_discountType ) {  
    switch( Discount.DiscountTypeEnum.getEnum( p_discountType) ) {
      case MULTIYEAR:
        createDiscount( p_discountType, DEFAULT_MULTIYEAR_DISCOUNT );
        break;
      case PREPAY:
        createDiscount( p_discountType, DEFAULT_PREPAY_DISCOUNT );
        break;
      case PROMOTION:
        createDiscount( p_discountType, DEFAULT_PROMOTION_DISCOUNT );
        break;
      case SND:
        createDiscount( p_discountType, DEFAULT_SND_DISCOUNT );
        break;
      default:
        throw new IllegalArgumentException( "Unexpected discount type" );
    }
  }
  
  @When( "^UI: User opens discount update page$" )
  public void openUpdatePage() {
    DiscountListPage.getDataTable().clickRowMenu( processParameter( getCurrentDiscount().name ), LocalizationHelper.getLocValue("COMMON.MODIFY") );
    DiscountUpdatePage.waitForLoaded();
  }
  
  @When( "^UI: User updates discount with '(.*)'$" )
  public void updateDiscount( String p_updateParameters ) {
    updateDiscountForm( p_updateParameters ).doUpdate();
    updateCurrentEntity( p_updateParameters );
  }

  private void updateCurrentEntity( String p_updateParameters ) {
    switch( getCurrentDiscount().entityType ) {
      case MULTIYEAR:
      case PREPAY:
        getCurrentDiscount().initEntityFromMap( buildDurationDiscountMap( buildDiscountMap( p_updateParameters ) ), false );
        break;
      case PROMOTION:
      case SND:
        getCurrentDiscount().initEntityFromMap( buildDiscountMap( p_updateParameters ), false );
        break;
      default:
        throw new IllegalArgumentException( "Unexpected discount type" );
    }
  }
  
  @When( "^UI: User updates discount form with '(.*)'$" )
  public DiscountUpdatePage updateDiscountForm( String p_updateParameters ) {
    return DiscountUpdatePage.getPage().fillDiscountInfo( buildDiscountMap( p_updateParameters ) );
  }
  
  @When( "^UI: User deletes discount$" )
  public void deleteDiscount() {  
    TableModule l_table = DiscountListPage.getDataTable();
    
    l_table.getTableRowMenuButton( l_table.findRowElementWithText( getCurrentDiscount().name ) ).click();
    DiscountListPage.clickButton( DiscountListPage.MENU_DIALOG, LocalizationHelper.getLocValue("COMMON.DELETE") );
    DiscountListPage.clickButton( DiscountListPage.DELETE_DIALOG, LocalizationHelper.getLocValue("COMMON.YES") );
    Selenide.sleep( 1000 );
  }
  
  @When( "^UI: User opens discount view page$" )
  public void openViewPage() {
    DiscountListPage.getDataTable().clickRowMenu( processParameter( getCurrentDiscount().name ), LocalizationHelper.getLocValue("COMMON.VIEW") );
    DiscountViewPage.waitForLoaded();
  }
  
  @When( "^UI: Verify discount on view page$" )
  public void verifyDiscountOnViewPage( String p_viewParameters ) {
    DiscountViewPage.verifyValuesUnderBoldLabels( JSONHelper.parseJsonStringToMap( processParameter( p_viewParameters ) ) );
  } 
  
  private void verifyDiscount( DiscountTypeEnum p_enum, Map<String, SelenideElement> p_tableRow ) {
    switch( p_enum ) {
      case MULTIYEAR:
        verifyMultiyear( p_tableRow );
        break;
      case PREPAY:
        verifyPrepay( p_tableRow );
        break;
      case PROMOTION:
        verifyPromotion( p_tableRow );
        break;
      case SND:
        veryfySND( p_tableRow );
        break;
      default:
        throw new IllegalArgumentException( "Unexpected discount type" );
    }
  }

  private void verifyMultiyear( Map<String, SelenideElement> p_tableRow ) {
    MultiYear l_multiYear = (MultiYear) getCurrentDiscount();
    assertEquals( l_multiYear.name, p_tableRow.get(LocalizationHelper.getLocValue("DISCOUNT.TITLE")).text() );
    assertEquals( l_multiYear.country, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.COUNTRY") ).text() );
    assertEquals( l_multiYear.vendor, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.VENDOR") ).text() );
    assertEquals( ( (HashMap) l_multiYear.durations.get( "value" ) ).get( "value" ) + ".00%", p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.PERCENTAGE") ).text() );
    MatcherAssert.assertThat( ( (HashMap) l_multiYear.durations.get( "value" ) ).get( "duration" ).toString(), Matchers.startsWith( p_tableRow.get(  LocalizationHelper.getLocValue("DISCOUNT.DURATION") ).text() ));
  }

  private void verifyPrepay( Map<String, SelenideElement> p_tableRow ) {
    PrePay l_prePay = (PrePay) getCurrentDiscount();
    assertEquals( l_prePay.name, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.TITLE") ).text() );
    assertEquals( l_prePay.country, p_tableRow.get(  LocalizationHelper.getLocValue("DISCOUNT.COUNTRY")  ).text() );
    assertEquals( l_prePay.vendor, p_tableRow.get(LocalizationHelper.getLocValue("DISCOUNT.VENDOR") ).text() );
    assertEquals( ( (HashMap) l_prePay.durations.get( "value" ) ).get( "value" ) + ".00%", p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.PERCENTAGE") ).text() );
    MatcherAssert.assertThat(( ( (HashMap) l_prePay.durations.get( "value" ) ).get( "duration" ).toString()),Matchers.startsWith( p_tableRow.get(LocalizationHelper.getLocValue("DISCOUNT.DURATION")).text()) );
  }

  private void verifyPromotion( Map<String, SelenideElement> p_tableRow ) {
    Promotion l_promotion = (Promotion) getCurrentDiscount();
    assertEquals( l_promotion.name, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.TITLE")  ).text() );
    assertEquals( l_promotion.value + ".00%", p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.PERCENTAGE")  ).text() );
    assertEquals( l_promotion.country, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.COUNTRY") ).text() );
    assertEquals( l_promotion.vendor, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.VENDOR") ).text() );
    assertEquals( l_promotion.minimum_limit + ".00", p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.LIMIT")  ).text() );
  }

  private void veryfySND(Map<String, SelenideElement> p_tableRow) {
    SND l_snd = (SND) getCurrentDiscount();
    assertEquals( l_snd.name, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.TITLE")  ).text() );
    assertEquals( l_snd.value + ".00%", p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.PERCENTAGE") ).text() );
    assertEquals( l_snd.country, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.COUNTRY")  ).text() );
    assertEquals( l_snd.vendor, p_tableRow.get( LocalizationHelper.getLocValue("DISCOUNT.VENDOR")  ).text() );
  }

  private String getSearchValue() {
    return currentDiscounts.get().size() > 0 
        ? getCurrentDiscount().name
        : processParameter( DEFAULT_NAME );
  }
  
  private String getDiscountIdFromEndpoint( Discount p_discount ) {
    return EntityRESTHelper.getEntityByText( p_discount.entityType, p_discount.name ).get( "id" ).toString();
  }
  
  private Discount getDiscount( String p_discountType, String p_discountParameters ) {
    switch( Discount.DiscountTypeEnum.getEnum( p_discountType ) ) {
      case MULTIYEAR:
        return new MultiYear( buildDurationDiscountMap( buildDiscountMapWithDefaulValues( p_discountParameters ) ) );
      case PREPAY:
        return new PrePay( buildDurationDiscountMap( buildDiscountMapWithDefaulValues( p_discountParameters ) ) );
      case PROMOTION:
        return new Promotion( buildDiscountMapWithDefaulValues( p_discountParameters ) );
      case SND:
        return new SND( buildDiscountMapWithDefaulValues( p_discountParameters ) );
      default:
        throw new IllegalArgumentException( "Invalid discount type" );
    }
  }

  private HashMap buildDurationDiscountMap( HashMap<String, String> p_parameterMap ) {
    HashMap<String, Object> l_durationDiscountMap = new HashMap<>();
    
    if( p_parameterMap.containsKey( "name" ) ) {
      l_durationDiscountMap.put( "name", p_parameterMap.get( "name" ) );
    }
    if ( p_parameterMap.containsKey( "vendor" ) ) {
      l_durationDiscountMap.put( "vendor", p_parameterMap.get( "vendor" ) );
    }
    if( p_parameterMap.containsKey( "country" ) ) {
      l_durationDiscountMap.put( "country", p_parameterMap.get( "country" ) );
    }
    if( p_parameterMap.containsKey( "value" ) && p_parameterMap.containsKey( "duration" ) ) {
      l_durationDiscountMap.put( "durations", new HashMap() {{
      put("value", new HashMap() {{ 
        put( "value", p_parameterMap.get( "value" ) );
        put( "duration", p_parameterMap.get( "duration" ) ); 
      }} );
      put("duration", new HashMap() {{ 
        put( "value", p_parameterMap.get( "value" ) );
        put( "duration", p_parameterMap.get( "duration" ) ); 
      }} );
    }} );
    }
    
    return l_durationDiscountMap;
  }

  private HashMap<String, String> buildDiscountMap( String p_parameters ) {
    return JSONHelper.parseJsonStringToMap( processParameter( p_parameters ) );
  }
  
  private HashMap<String, String> buildDiscountMapWithDefaulValues( String p_parameters ) {
    HashMap<String, String> l_discountMap = JSONHelper.parseJsonStringToMap( processParameter( p_parameters ) );
    
    if( !isValidValue( l_discountMap.get( "country" ) ) ) {
      l_discountMap.put( "country", "United Kingdom" );
    }
    if( !isValidValue( l_discountMap.get( "vendor" ) ) ) {
      l_discountMap.put( "vendor", "Cisco" );
    }
    if( l_discountMap.containsKey( "duration" ) && !isValidValue( l_discountMap.get( "duration" ) ) ) {
      l_discountMap.put( "duration", "1 Year" );
    }
    
    return l_discountMap;
  }
  
  private boolean isValidValue( String p_value ) {
    return p_value != null && !p_value.isEmpty();
  }
  
}
