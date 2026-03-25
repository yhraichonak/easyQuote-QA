package com.amag.easyquote.at.ui.modules.customer;
import com.amag.easyquote.at.api.entities.Customer;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class UpdateCustomerDialog extends BaseDialog
{
    CustomerInfoModule customerInfoModule;

    public UpdateCustomerDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("COMPANY.UPDATE_CUSTOMER"))));
        customerInfoModule= new CustomerInfoModule(dialogElement.find("app-update-customer"));
    }
    public UpdateCustomerDialog fillCustomerDetails(Customer customer) {
        customerInfoModule.fillCustomerDetails(customer);
        return this;
    }

    public void doUpdateAndSelect() {
        dialogElement.find(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("COMPANY.VIEW.UPDATE_SELECT")+"')]")).click();
    }
    public UpdateCustomerDialog doUpdate() {
        dialogElement.find(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("COMPANY.VIEW.UPDATE")+"')]")).click();
        return this;
    }
}