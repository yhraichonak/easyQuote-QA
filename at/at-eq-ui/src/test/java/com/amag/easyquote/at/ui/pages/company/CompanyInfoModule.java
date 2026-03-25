package com.amag.easyquote.at.ui.pages.company;

import com.amag.easyquote.at.api.entities.Company;
import com.amag.easyquote.at.ui.modules.*;
import com.amag.easyquote.at.ui.modules.address.AttachAddressesDialog;
import com.amag.easyquote.at.ui.modules.address.EditAddressDialog;
import com.amag.easyquote.at.ui.modules.contact.AttachContactsDialog;
import com.amag.easyquote.at.ui.modules.contact.EditContactDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.SelenideElement;

import java.util.HashMap;

/**
 * Created  by yhraichonak on 04/21/2023.
 **/
public class CompanyInfoModule extends CommonModule {

    SelenideElement containerElement;

    public CompanyInfoModule(SelenideElement containerElement) {
        this.containerElement = containerElement;
    }

    public CompanyInfoModule fillCompanyInfo(Company company) {
        fillInputElement(containerElement.$("#name"), company.companyName);
        fillInputElement(containerElement.$("#email"), company.emailAddress);
        containerElement.$("select[formcontrolname='sales_unit_id']").selectOptionByValue(company.salesUnitId);

        BasicPage.fillSelectElement(containerElement.$("ng-select[formcontrolname='vendor_id']"), company.vendor);
        fillInputElement(containerElement.$("#vat"), company.vatNumber);
        if (company.addressesString!=null) {
            String[] addresses = company.addressesString.split(",");
            String[] contacts = company.contactsString.split(",");
            attachAddresses(addresses);
            attachContacts(contacts);
            new TableModule(this.containerElement.find("app-compnay-contacts table.table")).clickRowMenu(contacts[0], LocalizationHelper.getLocValue("COMPANY.BUTTON.EDIT"));
            HashMap<String, String> contactDetails = new HashMap<>() {{
                put("is_default", "true");
                put("language", "EN - English");
                put("address", addresses[0]);
            }};
            new EditContactDialog().fillContactDetails(contactDetails).doUpdate();
            new TableModule(this.containerElement.find("app-compnay-addresses table.table")).clickRowMenu(addresses[0], LocalizationHelper.getLocValue("COMPANY.BUTTON.EDIT"));
            new EditAddressDialog().setDefault();
            new TableModule(this.containerElement.find("app-compnay-addresses table.table")).clickRowMenu(addresses[1], LocalizationHelper.getLocValue("COMPANY.BUTTON.EDIT"));
            new EditAddressDialog().setDefault();
        }
        return this;
    }

    public CompanyInfoModule attachAddresses(String [] addresses) {
        for (String address : addresses) {
            this.containerElement.find("app-compnay-addresses .fa-link").parent().click();
            new AttachAddressesDialog().attachAddress(address);
        }
        return this;
    }
    public CompanyInfoModule attachContacts(String [] contacts) {
        for (String contact : contacts) {
            this.containerElement.find("app-compnay-contacts .fa-link").parent().click();
            new AttachContactsDialog().attachContact(contact);
        }
        return this;
    }
}