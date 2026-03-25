package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class CreateNoteDialog extends BaseDialog {


    SelenideElement richTextElement;

    public CreateNoteDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("NOTE.ADD"))));

    }

    public CreateNoteDialog fillNotes(String notes) {
        BasicPage.fillRichTextElement(dialogElement.$("iframe.tox-edit-area__iframe"), notes);
        return this;
    }

    public void doClose() {
        clickButton(LocalizationHelper.getLocValue("COMMON.CLOSE"));
    }

    public void doAdd() {
        clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
    }
}