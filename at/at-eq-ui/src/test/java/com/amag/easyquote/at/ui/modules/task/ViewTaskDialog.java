package com.amag.easyquote.at.ui.modules.task;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ViewTaskDialog extends BaseDialog {
    TaskInfoModule taskInfoModule;

    public ViewTaskDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("TASK.VIEW_TASK"))));

    }
    public ViewTaskDialog(String altTitle) {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE2, LocalizationHelper.getLocValue("TASK.VIEW_TASK"),altTitle)));

    }
    public ViewTaskDialog verifyTaskDetails(HashMap taskdetails) {
        if (taskdetails.get("Name")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.NAME")+"']")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("Name").toString()));

        if (taskdetails.get("User")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.USER")+"']")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("User").toString()));

        if (taskdetails.get("Due")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.DUE")+"']")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("Due").toString()));

        if (taskdetails.get("Priority")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.PRIORITY")+"']")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("Priority").toString()));

        if (taskdetails.get("Detail")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.DETAILS")+"']")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("Detail").toString()));

        if (taskdetails.get("Status")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.STATUS")+"']/..")).sibling(0)
                    .shouldHave(Condition.text(taskdetails.get("Status").toString()));

        if (taskdetails.get("Reminder")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.REMINDER")+"']")).sibling(0)
                    .shouldHave(Condition.matchText(taskdetails.get("Reminder").toString()));

        if (taskdetails.get("Recurrence")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.RECURRENCE")+"']")).sibling(0)
                    .shouldHave(Condition.matchText(taskdetails.get("Recurrence").toString()));
        if (taskdetails.get("Type")!=null)
            dialogElement.find("label.btn-warning.active[btnradio='"+taskdetails.get("Type")+"']")
                    .should(Condition.exist);
        if (taskdetails.get("Files")!=null) {
            if (taskdetails.get("Files") instanceof ArrayList) {
                ((List)taskdetails.get("Files")).stream().map(t->
                        dialogElement.find("table").should(Condition.matchText("(?m)"+t)));
            }
        }
        return this;
    }

    public void doClose() {
        clickButton("Close");
    }

    public void doAdd() {
        clickButton("Audit");
    }

}