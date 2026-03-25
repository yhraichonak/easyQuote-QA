package com.amag.easyquote.at.ui.modules.address;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class AvailableAddressesDialog extends BaseDialog {

    public AvailableAddressesDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("WW.CONTRACT.SETUP.MODAL.ADDRESSES"))));
    }

    public TableModule getAddressesTable() {
        TableModule table=null;
        table = new TableModule(this.dialogElement.find(By.cssSelector("table.table")).shouldBe(Condition.visible));
        return table;
    }
    public void attachAddress(String address) {
        getAddressesTable().getRowElementWithText(address).find("input").click();
        doAttach();
    }
    public void attachAddress(String [] addresses) {
        for (String addr: addresses) {
            getAddressesTable().getRowElementWithText(addr).find("input").click();
        }
        doAttach();
    }

    public void doAttach() {
        this.dialogElement.find(By.xpath(".//button[.='Attach']")).click();
    }
}