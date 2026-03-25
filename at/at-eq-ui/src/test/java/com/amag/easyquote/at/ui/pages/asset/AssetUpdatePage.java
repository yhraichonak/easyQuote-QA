package com.amag.easyquote.at.ui.pages.asset;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.ui.modules.address.AttachAddressesDialog;
import com.amag.easyquote.at.ui.modules.asset.AssetInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import io.qameta.allure.Step;

public class AssetUpdatePage extends BasicPage {
  
  public static AssetUpdatePage getPage() {
    return getPage( AssetUpdatePage.class, false );
  }
  
  public static void waitForLoaded() {
    getButton( "Asset List" ).shouldBe( Condition.visible );
  }
    
  @Step
  public AssetUpdatePage fillAssetInfo( Asset p_asset ) {
    AssetInfoModule l_assetInfoModule = new AssetInfoModule();
    l_assetInfoModule.fillAssetDetails( p_asset );
    clickButton( LocalizationHelper.getLocValue("ASSET.WARRANTY"));
    waitForButtonSpinnerDisappears();
    l_assetInfoModule.updateAssetWithLoadedWarrantyData( p_asset );
    return this;
  }

  public void doUpdate() {
    clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE") );
    waitForSpinnerDisappears();
  }
  
  public AssetUpdatePage attachAddress( String p_address ) {
    clickButton( LocalizationHelper.getLocValue("ASSET.CHANGE_ADDRESS"));
    new AttachAddressesDialog().attachAddress( p_address );
    return this;
  }
  
  public AssetUpdatePage uploadImage( String p_image ) {
    $( "input#logo" ).uploadFile( FileHelper.getResourceFile( "testdata/" + p_image ) );
    waitForSpinnerDisappears();
    return this;
  }
  
}
