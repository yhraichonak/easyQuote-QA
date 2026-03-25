package com.amag.easyquote.at.ui.modules.task;

import com.amag.easyquote.at.api.entities.Task;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class ModifyTaskDialog extends BaseDialog {
    TaskInfoModule taskInfoModule;

    public ModifyTaskDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("COMMON.MODIFY"))));
        taskInfoModule = new TaskInfoModule(dialogElement.find("form"));
    }

    public ModifyTaskDialog(String altTitle) {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE2, LocalizationHelper.getLocValue("COMMON.MODIFY"),altTitle)));
        taskInfoModule = new TaskInfoModule(dialogElement.find("form"));
    }

    public ModifyTaskDialog fillTaskDetails(Task task) {
        taskInfoModule.fillTaskDetails(task);
        return this;
    }

    public void doClose() {
        clickButton("Close");
    }
    public void doUpdate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}