package com.amag.easyquote.at.ui.modules.asset;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class MoveAssetGroupItemsDialog extends BaseDialog
{

    public MoveAssetGroupItemsDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("WW.PACK.REVIEW.GROUP.MOVE_GROUP"))));
    }

    public TableModule getTableItems() {
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")));
    }
    public void moveToGroup(String targetGroup) {
        BasicPage.fillSelectElement(dialogElement.find("#target_group"),targetGroup);
        doMove();
    }

    public void doMove() {
      clickButton("Move");
    }
}