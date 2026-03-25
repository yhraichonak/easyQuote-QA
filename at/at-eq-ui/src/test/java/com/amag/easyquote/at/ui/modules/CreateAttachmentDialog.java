package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.api.entities.Attachment;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class CreateAttachmentDialog extends BaseDialog {

    public CreateAttachmentDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("DOC.ADD"))));
    }

    public CreateAttachmentDialog fillAttachment(Attachment attachment) {
        Selenide.$("select[formcontrolname='type']").selectOption(attachment.type);
        Selenide.$("input[type='file']").uploadFile(FileHelper.getResourceFile(attachment.file));
        return this;
    }

    public void doCreate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
    }
}