package com.amag.easyquote.at.ui.modules;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class AuditDialog extends BaseDialog {

    public AuditDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("COMMON.AUDIT"))));
    }

    public SelenideElement getLogsTableElement() {
       return this.dialogElement.findAll(By.cssSelector("table.log-table")).last();
    }
}