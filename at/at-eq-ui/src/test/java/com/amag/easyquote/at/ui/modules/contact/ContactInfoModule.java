package com.amag.easyquote.at.ui.modules.contact;

import com.amag.easyquote.at.api.entities.Contact;
import com.amag.easyquote.at.ui.modules.CommonModule;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.codeborne.selenide.SelenideElement;

import java.util.HashMap;

/**
 * Created  by user on 8/5/2021.
 **/
public class ContactInfoModule extends CommonModule {

    SelenideElement containerElement;

    public ContactInfoModule(SelenideElement containerElement) {
        this.containerElement = containerElement;
    }

    public void fillContactDetails(Contact contact) {
        //TODO: implement filling of the remaining details when needed
        fillInputElement(containerElement.$("input[formcontrolname='email']"),contact.email);
        fillInputElement(containerElement.$("input[formcontrolname='last_name']"),contact.lastName);
        fillInputElement(containerElement.$("input[formcontrolname='first_name']"),contact.firstName);
    }

    public void fillContactDetails(HashMap<String, String> contactInfo) {
        //TODO: implement filling of the remaining details when needed
        if (contactInfo.get("is_default")!=null)
            containerElement.find("input#is_default").setSelected(contactInfo.get("is_default").equalsIgnoreCase("true"));
        if (contactInfo.get("language")!=null)
            containerElement.find("select[formcontrolname='language_id']").selectOption(contactInfo.get("language"));
        if (contactInfo.get("address")!=null) {
            new TableModule(containerElement.find("table.table")).setRowRadioSelect(contactInfo.get("address"));
        }
    }
}