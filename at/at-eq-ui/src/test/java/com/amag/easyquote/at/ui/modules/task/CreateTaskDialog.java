package com.amag.easyquote.at.ui.modules.task;

import com.amag.easyquote.at.api.entities.Task;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class CreateTaskDialog extends BaseDialog {
    TaskInfoModule taskInfoModule;

    public CreateTaskDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE2, LocalizationHelper.getLocValue("TASK.TASK"),LocalizationHelper.getLocValue("TASK.CREATE_TASK"))));
        taskInfoModule = new TaskInfoModule(dialogElement.find("form"));
    }

    public CreateTaskDialog fillTaskDetails(Task task) {
        taskInfoModule.fillTaskDetails(task);
        return this;
    }

    public void doClose() {
        clickButton(LocalizationHelper.getLocValue("COMMON.CLOSE"));
    }

    public void doAdd() {
        clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
    }
    public void doUpdate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}