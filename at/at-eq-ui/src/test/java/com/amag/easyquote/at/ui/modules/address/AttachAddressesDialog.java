package com.amag.easyquote.at.ui.modules.address;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import static com.amag.easyquote.at.utils.LocalizationHelper.*;

import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.util.List;

public class AttachAddressesDialog extends BaseDialog {

    public AttachAddressesDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE4,
                tryGetLocValue("QUOTE.ADD.ATTACH_ADDRESS"),
                getLocValue("COMPANY.ADDRESS.ATTACH_ADDRESSES"),
                getLocValue("QUOTE_EXTRA.ATTACH_ADDRESS"),
                "QUOTE.ADD.ATTACH_ADDRESS")));
    }

    public TableModule getAddressesTable() {
        TableModule table=null;
        table = new TableModule(this.dialogElement.find(By.cssSelector("table.table")).shouldBe(Condition.visible));
        return table;
    }
    public void attachAddress(String address) {
        BasicPage.getDataTableSearch(dialogElement).val(address);
        Selenide.sleep(2000);
        getAddressesTable().getRowElementWithText(address).find("input").click();
        doAttach();
    }
    public void attachAddress(List<String> addresses) {
        getAddressesTable().getHeadersElements().findBy(Condition.matchText(LocalizationHelper.tryGetLocValue("ADDRESS.TABLE.TYPE"))).find("a").click();
        Selenide.sleep(1000);
        for (String addr: addresses) {
            BasicPage.getDataTableSearch().val(addr);
            Selenide.sleep(1000);
            getAddressesTable().getRowElementWithText(addr).find("input").click();
        }
        doAttach();
    }

    public void doAttach() {this.dialogElement.find("button.btn-success").click(); }
}