package com.amag.easyquote.at.ui.modules.asset;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class CreateAssetGroupDialog extends BaseDialog
{

    public CreateAssetGroupDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE2, LocalizationHelper.getLocValue("QUOTE.REVIEW.CREATE_GROUP"),"Create Group")));
    }

    public TableModule getTableItems() {
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")));
    }
    public void addGroup(String name, String query) {
        dialogElement.find("#name").val(name);
        dialogElement.find("#search").val(query);
        clickButton(LocalizationHelper.getLocValue("WW.BUTTON.SEARCH"), "Search");
        BasicPage.waitForSpinnerDisappears();
        doSave();
    }

    public void doSave() {
        clickButton(LocalizationHelper.getLocValue("COMMON.SAVE"), "Save");
    }

}