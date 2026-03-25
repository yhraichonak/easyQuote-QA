package com.amag.easyquote.at.ui.modules.contact;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.netty.channel.local.LocalAddress;
import org.openqa.selenium.By;

public class AvailableContactsDialog extends BaseDialog {

    public AvailableContactsDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("WW.CONTRACT.SETUP.MODAL.CONTACTS"))));
    }

    public TableModule getContactsTable() {
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")).shouldBe(Condition.visible));
    }

    public void attachContact(String contact) {
        getContactsTable().getRowElementWithText(contact).find("input").click();
        doAttach();
    }
    public void attachContacts(String [] contacts) {
        for (String contact:contacts) {
            getContactsTable().getRowElementWithText(contact).find("input").click();
        }
        doAttach();
    }

    public void doAttach() {
        this.dialogElement.find(By.xpath(".//button[.='Attach']")).click();
    }
}