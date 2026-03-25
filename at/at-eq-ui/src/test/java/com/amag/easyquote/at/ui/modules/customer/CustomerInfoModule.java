package com.amag.easyquote.at.ui.modules.customer;

import com.amag.easyquote.at.api.entities.Customer;
import com.amag.easyquote.at.ui.modules.CommonModule;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.List;

public class CustomerInfoModule extends CommonModule {

    public SelenideElement panelElement;
    SelenideElement containerElement;

    public CustomerInfoModule(SelenideElement containerElement) {
        this.containerElement = containerElement;
    }

    public void fillCustomerDetails(Customer customer) {
        fillInputElement(containerElement.$("input#email"),customer.emailAddress);

        if (customer.addresses != null) {
            if (customer.addresses.isEmpty()) {
               TableModule contactsTable=new TableModule(
                       containerElement.find("app-compnay-addresses")
                               .should(Condition.exist).scrollIntoView(true)).clearTable();
            }
        }
        if (customer.contacts != null) {
            if (customer.contacts.isEmpty()) {
                TableModule addressesTable=new TableModule(
                        containerElement.find("app-compnay-contacts")
                                .should(Condition.exist).scrollIntoView(true)).clearTable();
            }
        }
    }
}