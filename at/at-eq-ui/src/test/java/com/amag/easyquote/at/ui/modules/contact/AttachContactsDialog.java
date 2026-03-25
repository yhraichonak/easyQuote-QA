package com.amag.easyquote.at.ui.modules.contact;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.util.List;

import static com.amag.easyquote.at.utils.LocalizationHelper.getLocValue;
import static com.amag.easyquote.at.utils.LocalizationHelper.tryGetLocValue;

public class AttachContactsDialog extends BaseDialog {

    public AttachContactsDialog() {  this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE5,
            tryGetLocValue("QUOTE.ADD.ATTACH_CONTACT"),
            getLocValue("COMPANY.CONTACT.ATTACH_CONTACTS"),
            getLocValue("QUOTE_EXTRA.ATTACH_CONTACT"),
            getLocValue("COMPANY.CONTACT.ATTACH"),
            "QUOTE.ADD.ATTACH_CONTACT")));
    }

    public TableModule getContactsTable() {
        TableModule table=null;
        table = new TableModule(this.dialogElement.find(By.cssSelector("table.table")).shouldBe(Condition.visible));
        return table;
    }
    public void attachContact(String contact) {
        getContactsTable().getRowElementWithText(contact).find("input").click();
        doAttach();
    }
    public void attachContacts(List<String> contacts) {
        for (String contact: contacts) {
            getContactsTable().getRowElementWithText(contact).find("input").click();
        }
        doAttach();
    }
    public void doAttach() {this.dialogElement.find("button.btn-success").click(); }
}