package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class EditNoteDialog extends BaseDialog {


    SelenideElement richTextElement;

    public EditNoteDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("NOTE.EDIT"))));

    }

    public EditNoteDialog fillNotes(String notes) {
        BasicPage.fillRichTextElement(dialogElement.$("iframe.tox-edit-area__iframe"), notes);
        return this;
    }

    public void doUpdate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}