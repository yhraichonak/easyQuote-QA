package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class CustomersDialog extends BaseDialog{
    public CustomersDialog(Boolean isEndUser) {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE,isEndUser? LocalizationHelper.getLocValue("COMPANY.END_USER") :LocalizationHelper.getLocValue("COMPANY.CUSTOMERS"))));
    }
    public CustomersDialog searchFor(String searchTerm) {
        this.dialogElement.find(By.cssSelector("input[placeholder='Quick Search']")).val(searchTerm);
        this.dialogElement.find(By.cssSelector(".fa-search")).click();
        CommonSteps.waitForTimeout(1);
        return this;
    }
    public TableModule getCustomersTable() {
        int timeout=10;
        while (this.dialogElement.findAll(By.cssSelector("table.table")).filter(Condition.visible).size()==0){
            if (timeout==0) break;
            Selenide.sleep(1000);
            timeout--;
        }
        return new TableModule(this.dialogElement.find(By.cssSelector("table.table")).shouldBe(Condition.visible));
    }
}