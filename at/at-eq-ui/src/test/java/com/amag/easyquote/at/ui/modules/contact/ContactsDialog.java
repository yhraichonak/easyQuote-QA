package com.amag.easyquote.at.ui.modules.contact;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class ContactsDialog extends BaseDialog {

    public ContactsDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("COMPANY.CONTACT.TITLE"))));
    }
    public ContactsDialog searchFor(String searchTerm) {
        this.dialogElement.find(By.xpath(".//input[contains(@placeholder,'"+LocalizationHelper.getLocValue("COMMON.QUICK_SEARCH")+"') or contains(@placeholder,'search')]")).val(searchTerm);
        this.dialogElement.find(By.cssSelector(".fa-search")).click();
        CommonSteps.waitForTimeout(1);
        return this;
    }
    public TableModule getContactsTable() {
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")));
    }
}