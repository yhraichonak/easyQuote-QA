package com.amag.easyquote.at.ui.modules.contact;
import com.amag.easyquote.at.api.entities.Contact;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class UpdateContactDialog extends BaseDialog
{
    ContactInfoModule contactInfoModule;

    public UpdateContactDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("CONTACT.UPDATE"))));
        contactInfoModule= new ContactInfoModule(dialogElement.find("app-update-contact"));
    }
    public UpdateContactDialog fillContactDetails(Contact contact) {
        contactInfoModule.fillContactDetails(contact);
        return this;
    }

    public UpdateContactDialog doUpdateAndSelect() {
        dialogElement.find(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("CONTACT.UPDATE_SELECT")+"')]")).click();
        return this;
    }
    public UpdateContactDialog doUpdate() {
        dialogElement.find(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("CONTACT.UPDATE")+"')]")).click();
        return this;
    }
}