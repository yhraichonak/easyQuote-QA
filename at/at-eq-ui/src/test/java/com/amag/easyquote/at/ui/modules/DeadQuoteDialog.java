package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class DeadQuoteDialog extends BaseDialog {

    public DeadQuoteDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("WW.MODAL.DEAD"))));
    }

    public DeadQuoteDialog doConfirm(String reason) {
        new SelectModule(this.dialogElement.find("ng-select")).selectValue(reason);
        doSubmit();
        return this;
    }

    public void doSubmit() {
        this.dialogElement.find(By.xpath(".//button[.='"+LocalizationHelper.getLocValue("COMMON.SUBMIT")+"']")).click();
    }
}