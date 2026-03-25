package com.amag.easyquote.at.ui.modules.asset;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.ui.modules.CommonModule;
import com.amag.easyquote.at.ui.modules.SelectModule;
import com.amag.easyquote.at.utils.DateHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

import java.text.SimpleDateFormat;

import static com.codeborne.selenide.Selenide.$;

public class AssetInfoModule extends CommonModule {

  public void fillAssetDetails(Asset asset) { 
    if( isValidValue( asset.category ) ) {
      new SelectModule( $( "ng-select[formcontrolname='asset_category_id']" ) ).selectValue( asset.category );
    }
    fillInputElement( $( "textarea#product_description" ), asset.description );

    if( isValidValue( asset.vendor ) ) {
      new SelectModule( $( "ng-select[formcontrolname='vendor_id']" ) ).selectValue( asset.vendor );
    }
    fillInputElement( $( "input[formcontrolname='serial_number']" ), asset.serialNumber );
    fillInputElement( $( "input[formcontrolname='product_number']" ), asset.productNumber );

    
    if( asset.address !=null ) {
      $( "input[formcontrolname='address_1']" ).scrollIntoView( false );
      
      if( isValidValue( asset.address.type ) ) {
        $( "#address_type" ).selectOption( asset.address.type );
      }
      fillInputElement( $( "#base_warranty_start_date" ), asset.baseWarrantyStart );
      fillInputElement( $( "#base_warranty_end_date" ), asset.baseWarrantyEnd );

      if( asset.activeWarrantySameAsBase != null ) {
        $( "input#same" ).setSelected( asset.activeWarrantySameAsBase ).click();

        if( !asset.activeWarrantySameAsBase ) {
          fillInputElement( $( "#active_warranty_start_date" ).shouldBe( Condition.enabled ), asset.activeWarrantyStart );
          fillInputElement( $( "#active_warranty_end_date" ).shouldBe( Condition.enabled ), asset.activeWarrantyEnd );
        }
      }
      fillInputElement( $( "input[formcontrolname='address_1']" ), asset.address.address1 );
      fillInputElement( $( "input[formcontrolname='address_2']" ), asset.address.address2 );
      fillInputElement( $( "input[formcontrolname='city']" ), asset.address.city );
      fillInputElement( $( "input[formcontrolname='state']" ), asset.address.state );
      fillInputElement( $( "input[formcontrolname='post_code']" ), asset.address.zip );
      if( isValidValue( asset.address.country ) ) {
        new SelectModule( $( "ng-select[formcontrolname='country_id']" ) ).selectValue( asset.address.country );
      }
    }

  }
  
  public void updateAssetWithLoadedWarrantyData( Asset p_asset ) {
    if( p_asset.description == null || !p_asset.description.equals( getFieldText( "product_description" ) ) ) {
      p_asset.description = getFieldText( "product_description" );
    }
    String baseWarrantyStartDate =getFieldText( "base_warranty_start_date" );
    String baseWarrantyEndDate =getFieldText( "base_warranty_end_date" );
    if (baseWarrantyStartDate.matches("\\d\\d\\.\\d\\d\\.\\d\\d\\d\\d"))
    {
      try {
        baseWarrantyStartDate = DateHelper.reformatDate(baseWarrantyStartDate, "dd.MM.yyyy", "MM/dd/yyyy");
      }catch (Throwable t){}
      try {
        baseWarrantyEndDate = DateHelper.reformatDate(baseWarrantyEndDate, "dd.MM.yyyy", "MM/dd/yyyy");
      }catch (Throwable t){}
    }
    if( p_asset.baseWarrantyStart == null || !p_asset.baseWarrantyStart.equals( baseWarrantyStartDate ) ) {
      p_asset.baseWarrantyStart = baseWarrantyStartDate;

    }
    if( p_asset.baseWarrantyEnd == null || !p_asset.baseWarrantyEnd.equals( baseWarrantyEndDate) ) {
      p_asset.baseWarrantyEnd = baseWarrantyEndDate;
    }
  }
  
  private boolean isValidValue( String p_value ) {
    return p_value != null && !p_value.isEmpty();
  }

}



