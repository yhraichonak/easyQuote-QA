package com.amag.easyquote.at.ui.modules.asset;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;
public class UpdateAssetGroupDialog extends BaseDialog
{

    public UpdateAssetGroupDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("WW.PACK.REVIEW.GROUP.UPDATE_GROUP"))));
    }

    public TableModule getTableItems() {
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")));
    }
    public void updateGroup(String name, String query, String [] assets) {
        dialogElement.find("#name").val(name);
        dialogElement.find("#search").val(query);
        TableModule dataTable=getTableItems();
        dataTable.unselectAllItems();
        for (String asset:assets){
            getTableItems().setRowSelect(asset, true);
        }
        doUpdate();
    }

    public void doUpdate() {
      clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}