package com.amag.easyquote.at.ui.modules.contact;
import com.amag.easyquote.at.api.entities.Contact;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.util.HashMap;

public class EditContactDialog extends BaseDialog
{
    ContactInfoModule contactInfoModule;

    public EditContactDialog() {
        this.dialogElement = Selenide.$("app-mod-edit-contact");
        contactInfoModule= new ContactInfoModule(dialogElement);
    }
    public EditContactDialog fillContactDetails(Contact contact) {
        contactInfoModule.fillContactDetails(contact);
        return this;
    }
    public EditContactDialog fillContactDetails(HashMap<String,String> contactDetails) {
        contactInfoModule.fillContactDetails(contactDetails);
        return this;
    }

    public EditContactDialog doUpdate() {
        dialogElement.find("button[type='submit']").click();
        return this;
    }
}