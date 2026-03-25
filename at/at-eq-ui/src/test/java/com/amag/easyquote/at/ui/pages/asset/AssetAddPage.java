package com.amag.easyquote.at.ui.pages.asset;

import static com.codeborne.selenide.Selenide.$;

import com.amag.easyquote.at.utils.LocalizationHelper;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.ui.modules.address.AttachAddressesDialog;
import com.amag.easyquote.at.ui.modules.asset.AssetInfoModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

public class AssetAddPage extends BasicPage {
  
  private static final String URL = "/assets/add";
  
  @Step("Open page")
  public static AssetAddPage open() {
    Selenide.open( URL );
    waitForLoaded();
    return getPage();
  }
  
  public static AssetAddPage getPage() {
    return getPage( AssetAddPage.class, false );
  }

  public static void waitForLoaded() {
    $("app-asset-add").shouldBe( Condition.visible );
  }
    
  @Step
  public AssetAddPage fillAssetInfo( Asset p_asset ) { 
    AssetInfoModule l_assetInfoModule = new AssetInfoModule();
    l_assetInfoModule.fillAssetDetails( p_asset );
    clickButton(LocalizationHelper.getLocValue("ASSET.WARRANTY"));
    waitForButtonSpinnerDisappears();
    l_assetInfoModule.updateAssetWithLoadedWarrantyData( p_asset );
    return this;
  }
  
  public void doSave() {
    clickButton( LocalizationHelper.getLocValue("COMMON.SAVE") );
    waitForSpinnerDisappears();
  }

  public AssetAddPage attachAddress( String p_address ) {
    clickButton( LocalizationHelper.getLocValue("QUOTE.ADD.ATTACH_ADDRESS") );
    new AttachAddressesDialog().attachAddress( p_address );
    return this;
  }
  
  public AssetAddPage uploadImage( String p_image ) {
    $( "input#logo" ).uploadFile( FileHelper.getResourceFile( "testdata/" + p_image ) );
    waitForSpinnerDisappears();
    return this;
  }
  
}
