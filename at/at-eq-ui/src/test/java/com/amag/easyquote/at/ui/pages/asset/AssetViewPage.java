package com.amag.easyquote.at.ui.pages.asset;

import static com.amag.easyquote.at.utils.LocalizationHelper.*;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Map;

import org.openqa.selenium.By;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.api.entities.BasicEntity.BasicEntityTypeEnum;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;

public class AssetViewPage extends BasicPage {
  
  public static AssetViewPage getPage() {
    return getPage( AssetViewPage.class, false );
  }

  public static void waitForLoaded() {
    $( "div.mat-tab-body-wrapper" ).shouldBe( Condition.visible );
  }

  public static void verifyAsset( Asset p_currentAsset ) {
    assertEquals( getLabeledValue(getLocValue("ASSET.VENDOR")), p_currentAsset.vendor != null ? getVendorCodeByName( p_currentAsset.vendor ) : getVendorCodeByName( "Lenovo" ) );
    assertEquals( getLabeledValue( getLocValue("ASSET.SNO")), p_currentAsset.serialNumber );
    //assertEquals( getLabeledValue( getLocValue("ASSET.PNO")), p_currentAsset.productName );
    assertEquals( getLabeledValue( getLocValue("ASSET.CATEGORY") ), p_currentAsset.category != null ? p_currentAsset.category : "Hardware" );
    
    if( p_currentAsset.description != null ) {
      assertEquals( getLabeledValue(  getLocValue("ASSET.DESCRIPTION") ), p_currentAsset.description );
    }
    
    assertEquals( getLabeledValue(  getLocValue("ASSET.BASE_START") ), p_currentAsset.baseWarrantyStart.replace(".","/"));
    assertEquals( getLabeledValue(  getLocValue("ASSET.BASE_END") ), p_currentAsset.baseWarrantyEnd.replace(".","/") );
    if( p_currentAsset.activeWarrantySameAsBase == null || p_currentAsset.activeWarrantySameAsBase ) {
      assertEquals( getLabeledValue( getLocValue("ASSET.ACTIVE_START")), p_currentAsset.baseWarrantyStart.replace(".","/") );
      assertEquals( getLabeledValue( getLocValue("ASSET.ACTIVE_END")), p_currentAsset.baseWarrantyEnd.replace(".","/") );
    } else {
      assertEquals( getLabeledValue(  getLocValue("ASSET.ACTIVE_START")), p_currentAsset.activeWarrantyStart.replace(".","/") );
      assertEquals( getLabeledValue( getLocValue("ASSET.ACTIVE_END")), p_currentAsset.activeWarrantyEnd.replace(".","/") );
    }
    
    Map<String, SelenideElement> l_rowCells = getDataTable().getRowCellMapWithText( p_currentAsset.address.address1 );
    assertEquals( l_rowCells.get( getLocValue("ADDRESS.TABLE.TYPE")).text(), p_currentAsset.address.type != null ? p_currentAsset.address.type : "Equipment" );
    assertTrue( l_rowCells.get(  getLocValue("ADDRESS.TABLE.ADDRESS_1")).text().contains( p_currentAsset.address.address1 ) );
    
    if( p_currentAsset.address.address2 != null ) {
      assertTrue( l_rowCells.get( getLocValue("ADDRESS.TABLE.ADDRESS_2")).text().contains( p_currentAsset.address.address2 ) );
    }
    if( p_currentAsset.address.city != null ) {
      assertEquals( l_rowCells.get( getLocValue("ADDRESS.TABLE.CITY") ).text(), p_currentAsset.address.city );
    }
    if( p_currentAsset.address.zip != null ) {
      assertEquals( l_rowCells.get( getLocValue("ADDRESS.TABLE.POST_CODE") ).text(), p_currentAsset.address.zip );
    }
    if( p_currentAsset.address.state != null ) {
      assertEquals( l_rowCells.get( getLocValue("ADDRESS.TABLE.STATE")  ).text(), p_currentAsset.address.state );
    }

    assertEquals( l_rowCells.get( getLocValue("ADDRESS.TABLE.COUNTRY")  ).text(), p_currentAsset.address.country != null ? getCountryByCode( p_currentAsset.address.country ) : getCountryByCode( "GB" ) );
  }
  
  public static void verifyImage() {
    assertFalse( "View asset page does not display the image", $( "div.card" ).find( "img" ).getAttribute( "src" ).contains( "placeholder-image" ) );
  }
  
  private static String getCountryByCode( String p_countryCode ) {
    return (String) EntityRESTHelper.getEntityByText( BasicEntityTypeEnum.COUNTRY, p_countryCode ).get( "name" );
  }
  
  private static String getVendorCodeByName( String p_vendorName ) {
    return (String) EntityRESTHelper.getEntityByText( BasicEntityTypeEnum.VENDOR, p_vendorName ).get( "short_code" );
  }

}
