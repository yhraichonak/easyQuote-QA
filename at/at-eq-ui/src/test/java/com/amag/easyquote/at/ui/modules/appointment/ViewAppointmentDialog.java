package com.amag.easyquote.at.ui.modules.appointment;

import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ViewAppointmentDialog extends BaseDialog {
    AppointmentInfoModule appointmentInfoModule;

    public ViewAppointmentDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("APP.VIEW_APP"))));

    }
    public ViewAppointmentDialog(String alternativeTitle) {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE2, LocalizationHelper.getLocValue("APP.VIEW_APP"), alternativeTitle)));

    }
    public ViewAppointmentDialog verifyAppointmentDetails(HashMap details) {
        if (details.get("Subject")!=null)
            dialogElement.find(By.xpath(".//label[contains(.,'"+LocalizationHelper.getLocValue("APP.SUBJECT")+"')]")).sibling(0)
                    .shouldHave(Condition.text(details.get("Subject").toString()));

        if (details.get("User")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.USER")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("User").toString()));

        if (details.get("Start")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.START_DUE")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("Start").toString()));

        if (details.get("Due")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.START_DUE")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("Due").toString()));

        if (details.get("Priority")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.PRIORITY")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("Priority").toString()));

        if (details.get("Detail")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.DETAIL")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("Detail").toString()));

        if (details.get("Status")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.STATUS")+"']")).sibling(0)
                    .shouldHave(Condition.text(details.get("Status").toString()));

        if (details.get("Reminder")!=null)
            dialogElement.find(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.REMINDER")+"']")).sibling(0)
                    .shouldHave(Condition.matchText(details.get("Reminder").toString()));

        if (details.get("Type")!=null)
            dialogElement.find("label.btn-warning.active[btnradio='"+details.get("Type")+"']")
                    .should(Condition.exist);

        if (details.get("Files")!=null) {
            if (details.get("Files") instanceof ArrayList) {
                ((List)details.get("Files")).stream().map(t->
                        dialogElement.find("table").should(Condition.matchText("(?m)"+t)));
            }else{
                throw new AssertionError("Not implemented assertion files by string");
            }
        }

        if (details.get("Linked items")!=null) {
            dialogElement.findAll("mat-expansion-panel").last().should(Condition.matchText("(?m)"+details.get("Linked items")));
        }
        return this;
    }

    public void doClose() {
        clickButton(LocalizationHelper.getLocValue("COMMON.CLOSE"));
    }

    public void doAdd() {
        clickButton(LocalizationHelper.getLocValue("COMMON.AUDIT"));
    }

}