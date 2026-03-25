package com.amag.easyquote.at.ui.modules.appointment;

import com.amag.easyquote.at.api.entities.Appointment;
import com.amag.easyquote.at.ui.modules.CommonModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.util.Map;

/**
 * Created  by user on 10/25/2021.
 **/
public class AppointmentInfoModule extends CommonModule {

    SelenideElement containerElement;

    public AppointmentInfoModule(SelenideElement containerElement) {
        this.containerElement = containerElement;
    }

    public AppointmentInfoModule fillAppointmentDetails(Appointment appointment) {
        if (appointment.type!=null) containerElement.$("label[btnradio='"+appointment.type+"']").click();
        fillInputElement(containerElement.$("input[formcontrolname='subject']"), appointment.subject);
        if (appointment.location!=null)   fillInputElement(containerElement.$("input[formcontrolname='location']"), appointment.location);
        if (appointment.type!=null) containerElement.$("label[btnradio='"+appointment.type+"']").click();
        if (appointment.users!=null) {
            BasicPage.fillSelectElement(containerElement.$("ng-select[formcontrolname='users']"), appointment.users);
            containerElement.find(By.xpath(".//label[contains(@class, 'form-label') and .='"+ LocalizationHelper.getLocValue("APP.USERS") +"']")).click();
        }
        if (appointment.startDate!=null) {
            SelenideElement startDateInput=containerElement.$("input[formcontrolname='start_date']");
            startDateInput.click();
            for(int i = 0; i < 50; ++i)  startDateInput.sendKeys(Keys.BACK_SPACE);
            fillInputElement(containerElement.$("input[formcontrolname='start_date']"), appointment.startDate);
            Selenide.$(By.xpath(".//owl-date-time-container//button[contains(@class,'owl-dt-control-button') and .='Cancel']")).click();
        }
        if (appointment.dueDate!=null) {
            SelenideElement startDateInput=containerElement.$("input[formcontrolname='end_date']");
            startDateInput.click();
            for(int i = 0; i < 50; ++i)  startDateInput.sendKeys(Keys.BACK_SPACE);
            fillInputElement(containerElement.$("input[formcontrolname='end_date']"), appointment.dueDate);
            Selenide.$(By.xpath(".//owl-date-time-container//button[contains(@class,'owl-dt-control-button') and .='Cancel']")).click();
        }
        if (appointment.reminder!=null) {
            SelenideElement elementContainer=containerElement.$(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("APP.REMINDER")+"']")).sibling(0).find("mat-expansion-panel");
            elementContainer.find("mat-expansion-panel-header").click();
            elementContainer.find("select[formcontrolname='reminder_start_date_offset']").selectOption(appointment.reminder);

        }

        if ((appointment.files!=null) && !appointment.files.isEmpty()) {
            for (Map.Entry<String, String> file : appointment.files.entrySet()) {
                containerElement.$("input[formcontrolname='file']").uploadFile(FileHelper.getResourceFile(file.getKey()));
                containerElement.$("select[formcontrolname='type']").selectOption(file.getValue());
                containerElement.$(By.xpath(".//button[.='"+LocalizationHelper.getLocValue("COMMON.UPLOAD")+"']")).click();
            }
        }

        if ((appointment.linkedItems!=null) && !appointment.linkedItems.isEmpty()) {
            //TODO: get rid of hardcoded sleep
            Selenide.sleep(1000);
            SelenideElement panelHeader=containerElement.findAll("mat-expansion-panel-header").filterBy(Condition.text(LocalizationHelper.getLocValue("APP.LINKED_ITEMS"))).first();
            if (!panelHeader.getAttribute("class").contains("mat-expanded")) panelHeader.click();
            for (Map.Entry<String, String> linkedItem : appointment.linkedItems.entrySet()) {
                SelenideElement panelBody=panelHeader.sibling(0);
                panelBody.findAll("div[role='tab']").findBy(Condition.text(linkedItem.getValue())).click();
                panelBody.findAll("a.link-item-button").findBy(Condition.matchText(linkedItem.getKey())).click();
            }
        }
        BasicPage.fillRichTextElement(containerElement.$(".tox-edit-area__iframe").shouldBe(Condition.visible), appointment.details);
        return this;
    }
}