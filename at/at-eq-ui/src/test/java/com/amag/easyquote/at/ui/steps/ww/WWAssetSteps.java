package com.amag.easyquote.at.ui.steps.ww;

import static com.amag.easyquote.at.utils.LocalizationHelper.getLocValue;
import static io.restassured.RestAssured.*;

import com.amag.easyquote.at.api.entities.Address;
import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.asset.AssetAddPage;
import com.amag.easyquote.at.ui.pages.asset.AssetListPage;
import com.amag.easyquote.at.ui.pages.asset.AssetUpdatePage;
import com.amag.easyquote.at.ui.pages.asset.AssetViewPage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.utils.JSONHelper;

import static com.amag.easyquote.at.utils.LocalizationHelper.*;

import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class WWAssetSteps extends BaseSteps {
  
  private String m_currentImageUrl;

  private static final String DEFAULT_ASSET = "{"
      + "\"serialNumber\":\"sn_[UNIQUE]\","
      + "\"productNumber\":\"999\","
      + "\"baseWarrantyStart\":\"01/01/2001\","
      + "\"baseWarrantyEnd\":\"01/01/2021\","
      + "\"address\":{ \"address1\":\"address1\" }"
      + "}";
  
  @When( "^UI: The user fills asset details$" )
  public AssetAddPage fillAssetForm( String p_assetDetails ) {
    return AssetAddPage.open().fillAssetInfo( new Asset( buildAssetMap( p_assetDetails, false ) ) );
  }
  
  @When( "^UI: The user creates asset(| with attached address| with uploaded image)$" )
  public void user_creates_asset( String p_option, String p_assetDetails ) {
    Asset l_testAsset = new Asset( buildAssetMap( p_assetDetails, false ) );
    AssetAddPage l_page = AssetAddPage.open().fillAssetInfo( l_testAsset );
    
    if( p_option.contains( "attached address" ) ) {
      l_page.attachAddress( "Hardware" );
    } else if( p_option.contains( "uploaded image" ) ) {
      uploadImage( "asset_image.jpg" );
    }
    l_page.doSave();
    saveCurrentAddress( l_testAsset.address );
    saveCurrentAsset( l_testAsset );
  }
  
  @Given( "^UI: The user creates default asset$" )
  public void createDefaultAsset() { 
    user_creates_asset( "", DEFAULT_ASSET );
  }
  
  @When( "^UI: User updates the asset(| with attached address| with uploaded image)$" )
  public void updateAsset( String p_option, String p_assetDetails ) {
    AssetListPage.getDataTable().clickRowMenu( getCurrentAsset().serialNumber, LocalizationHelper.getLocValue("COMMON.MODIFY"));

    Asset l_updatedAsset = getCurrentAsset().initEntityFromMap( buildAssetMap( p_assetDetails, false ), false );
    AssetUpdatePage l_page =  AssetUpdatePage.getPage().fillAssetInfo( l_updatedAsset );
    
    if( p_option.contains( "attached address" ) ) {
      l_page.attachAddress( "Hardware" );
    } else if( p_option.contains( "uploaded image" ) ) {
      uploadImage( "asset_image.jpg" );
    } 
    l_page.doUpdate();
  }

  @When( "^UI: User updates the asset form$")
  public void updateAssetForm( String p_assetDetails ) {
    AssetListPage.getDataTable().clickRowMenu( getCurrentAsset().serialNumber, LocalizationHelper.getLocValue("COMMON.MODIFY") );
    AssetUpdatePage.getPage().fillAssetInfo( new Asset( buildAssetMap( p_assetDetails, true ) ) );
  }
  
  @Then( "^UI: Verify the asset(| is not) in the table$" )
  public void verifyAssetInTable( String p_condition ) {
    AssetListPage.waitForLoaded();
    
    Map<String, SelenideElement> l_rowCells = BasicPage.getPage( AssetListPage.class ).getDataTable().getRowCellMapWithText( getCurrentAsset().serialNumber );
    if( p_condition.contains( "not" ) ) {
      assertNull( l_rowCells );
    } else {
      verifyAsset( l_rowCells );
    }
  }
  
  @When( "^UI: User deletes the asset$" )
  public void deleteDiscount() {  
    TableModule l_table = AssetListPage.getDataTable();
    
    l_table.getTableRowMenuButton( l_table.findRowElementWithText( getCurrentAsset().serialNumber ) ).click();
    AssetListPage.clickButton( $( "div.mat-menu-content" ), LocalizationHelper.getLocValue("COMMON.DELETE") );
    AssetListPage.clickButton( $( ".swal2-popup.swal2-modal" ), LocalizationHelper.getLocValue("COMMON.YES") );
    Selenide.sleep( 1000 );
  }
  
  @When( "^UI: User views the asset(| in new page)$" )
  public void viewAsset( String p_condition ) {
    if( p_condition.contains( "new page" ) ) {
      AssetListPage.getDataTable().clickRowMenu( getCurrentAsset().serialNumber, LocalizationHelper.getLocValue("COMMON.VIEW_TAB") );
      Selenide.switchTo().window( 1 );
    } else {
      AssetListPage.getDataTable().clickRowMenu( getCurrentAsset().serialNumber, LocalizationHelper.getLocValue("COMMON.VIEW"));
    }
  }
  
  @Then( "^UI: Verify the asset on view page$" )
  public void verifyOnViewPage() {
    AssetViewPage.waitForLoaded();
    AssetViewPage.verifyAsset( getCurrentAsset() );
  }
  
  @Then( "^UI: Verify the uploaded image on view page$" )
  public void verifyImageOnViewPage() {
    AssetViewPage.waitForLoaded();
    AssetViewPage.verifyImage();
  }
  
  @Then( "^UI: Verify the asset (has|does not have) an image$" )
  public void verifyImage( String p_option ) {
    AssetListPage.waitForLoaded();
    SelenideElement l_row = BasicPage.getPage( AssetListPage.class ).getDataTable().findRowElementWithText( getCurrentAsset().serialNumber );
    if( p_option.contains( "not" ) ) {
      assertTrue( "The asset does not contain the placeholder image", l_row.find( "img" ).getAttribute( "src" ).contains( "placeholder-image" ) );
    } else {
      assertFalse( "Image wasn't uploaded. The asset still contains the placeholder image", l_row.find( "img" ).getAttribute( "src" ).contains( "placeholder-image" ) );
    }
  }
  
  @When( "^UI: User uploads the image '(.*)'$" )
  public void uploadImage( String p_image ) {
    AssetAddPage.getPage().uploadImage( p_image );
  }
  
  @When( "^Save the current image URL$")
  public void saveCurrentImage() {
    m_currentImageUrl = getAssetImageUrl( getCurrentAsset() );
  }
  
  @Then( "^UI: Verify the image was updated$")
  public void verifyImageUpdated() {
    byte[] l_oldBytes = given()
        .get( m_currentImageUrl )
        .body()
        .asByteArray();
    
    byte[] l_newBytes = given()
        .get( getAssetImageUrl( getCurrentAsset() ) )
        .body()
        .asByteArray();

    assertFalse( "The image wasn't updated", Arrays.equals( l_oldBytes, l_newBytes ) );
  }
  
  private void verifyAsset( Map<String, SelenideElement> l_rowCells ) {
    assertEquals( l_rowCells.get(getLocValue("ASSET.SNO") ).text(), getCurrentAsset().serialNumber );
    assertEquals( l_rowCells.get(getLocValue( "ASSET.PNO" )).text(), getCurrentAsset().productNumber );
    assertEquals( l_rowCells.get(getLocValue( "ASSET.BASE_START" )).text(), getCurrentAsset().baseWarrantyStart );
    assertEquals( l_rowCells.get(getLocValue( "ASSET.BASE_END" )).text(), getCurrentAsset().baseWarrantyEnd );
    
    if( getCurrentAsset().activeWarrantySameAsBase == null || getCurrentAsset().activeWarrantySameAsBase ) {
      assertEquals( l_rowCells.get(getLocValue("ASSET.ACTIVE_START") ).text(), getCurrentAsset().baseWarrantyStart );
      assertEquals( l_rowCells.get(getLocValue("ASSET.ACTIVE_END" )).text(), getCurrentAsset().baseWarrantyEnd );
    } else {
      assertEquals( l_rowCells.get( getLocValue("ASSET.ACTIVE_START") ).text(), getCurrentAsset().activeWarrantyStart );
      assertEquals( l_rowCells.get( getLocValue("ASSET.ACTIVE_END")).text(), getCurrentAsset().activeWarrantyEnd );
    }
  }
  
  private void saveCurrentAsset( Asset p_asset ) {
    addCurrentEntity( p_asset.withId( EntityRESTHelper.getEntityByText( BasicEntity.BasicEntityTypeEnum.ASSET, p_asset.serialNumber ).get( "id" ).toString() ) );
  }
  
  private void saveCurrentAddress( Address p_address ) {
    if( p_address.address1 == null ) {
      return;
    }
    addCurrentEntity( p_address.withId( EntityRESTHelper.getEntityByText( BasicEntity.BasicEntityTypeEnum.ADDRESS, p_address.address1 ).get( "id" ).toString() ) );
  }
  
  private HashMap<String, String> buildAssetMap( String p_assetDetails, boolean p_allowEmptyValues ) {
    if( p_assetDetails.isEmpty() ) {
      return null;
    }
    HashMap<String, String> l_assetMap = JSONHelper.parseJsonStringToMap( processParameter( p_assetDetails ) );
    if( !p_allowEmptyValues ) {
      l_assetMap.entrySet().removeIf( i -> i.getValue() instanceof String && i.getValue().isEmpty() );
    }
    return l_assetMap;
  }
  
  private String getAssetImageUrl( Asset p_currentAsset ) {
    return (String) EntityRESTHelper.getEntityByText( p_currentAsset.entityType, p_currentAsset.serialNumber ).get( "product_image" );
  }
  
}
