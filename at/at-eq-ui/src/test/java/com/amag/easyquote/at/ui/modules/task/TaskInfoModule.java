package com.amag.easyquote.at.ui.modules.task;

import com.amag.easyquote.at.api.entities.Task;
import com.amag.easyquote.at.ui.modules.CommonModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.Map;

/**
 * Created  by user on 10/25/2021.
 **/
public class TaskInfoModule extends CommonModule {

    SelenideElement containerElement;

    public TaskInfoModule(SelenideElement containerElement) {
        this.containerElement = containerElement;
    }

    public TaskInfoModule fillTaskDetails(Task task) {
        fillInputElement(containerElement.$("input[formcontrolname='name']"), task.name);
        if (task.type!=null) containerElement.$("label[btnradio='"+task.type+"']").click();
        BasicPage.fillSelectElement(containerElement.$("ng-select[formcontrolname='users']"), task.users);
        fillInputElement(containerElement.$("input[formcontrolname='expiry_date']"), task.dueDate);
        containerElement.$("select[formcontrolname='priority']").selectOption( task.priority);
//        if (task.status!=null)containerElement.$(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.STATUS")+"']/..")).sibling(0).find("select").selectOption(task.status);
        if (task.status!=null)containerElement.$(By.xpath(".//label[.='Status']/..")).sibling(0).find("select").selectOption(task.status);
        if (task.reminder!=null) {
            SelenideElement elementContainer=containerElement.$(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.REMINDER")+"']")).sibling(0).find("mat-expansion-panel");
            elementContainer.find("mat-expansion-panel-header").click();
            elementContainer.find("input[formcontrolname='reminder_date']").val(task.reminder);

        }
        if (task.recurrence!=null) {
            SelenideElement elementContainer=containerElement.$(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("TASK.RECURRENCE")+"']")).sibling(0).find("mat-expansion-panel");
            elementContainer.find("mat-expansion-panel-header").click();
            String [] reccurenceParts=task.recurrence.split(";");
            String repeat,startsOn,ends;
            repeat=reccurenceParts[1];
            startsOn=reccurenceParts[2];
            ends=reccurenceParts[3];
            switch (reccurenceParts[0]){
                case "Daily":
                    elementContainer.find("label[btnradio='Daily']").click();
                    if (repeat.contains("every")) {
                        elementContainer.find("input[value='Daily']").click();
                        elementContainer.find("input[formcontrolname='daily_repeat_day']").val(repeat.replaceAll("[^0-9]", ""));
                    } else {
                        elementContainer.find("input[value='AfterNDays']").click();
                        elementContainer.find("input[formcontrolname='daily_repeat_after']").val(repeat.replaceAll("[^0-9]", ""));
                    }
                    break;
                case "Weekly":
                    elementContainer.find("label[btnradio='Weekly']").click();
                    if (repeat.contains("every")) {
                        elementContainer.find("input[value='Weekly']").click();
                        elementContainer.find("input[formcontrolname='weekly_repeat_day']").val(repeat.replaceAll("[^0-9]", ""));
                        String repeatDay=repeat.split("on")[1].trim();
                        elementContainer.find("label[formcontrolname='week_mon']").click();
                        elementContainer.find("label[formcontrolname='week_"+repeatDay.toLowerCase().substring(0,3)+"']").click();
                    } else {
                        elementContainer.find("in@rut[value='AfterNWeeks']").click();
                        elementContainer.find("input[formcontrolname='weekly_repeat_after']").val(repeat.replaceAll("[^0-9]", ""));
                    }
                    break;
                case "Monthly":
                case "Yearly":
                    throw new AssertionError("Implementation required for recurrences MONTHLY and YEARLY");
                default:
            }
            elementContainer.find("input[formcontrolname='start_on']").val(startsOn);
            if (ends.contains("after")) {
                elementContainer.find("input[value='After']").click();
                elementContainer.find("input[formcontrolname='end_after']").val(repeat.replaceAll("[^0-9]", ""));
            } else if (ends.contains("on")) {
                elementContainer.find("input[value='On']").click();
                elementContainer.find("input[formcontrolname='end_date']").val(repeat.replaceAll("[^0-9]", ""));
            } else   elementContainer.find("input[value='Never']").click();
        }
        if ((task.files!=null) && !task.files.isEmpty()) {
            for (Map.Entry<String, String> file : task.files.entrySet()) {
                containerElement.$("input[formcontrolname='file']").uploadFile(FileHelper.getResourceFile(file.getKey()));
                containerElement.$("select[formcontrolname='type']").selectOption(file.getValue());
                containerElement.$(By.xpath(".//button[.='"+ LocalizationHelper.getLocValue("COMMON.UPLOAD") +"']")).click();
            }
        }
        BasicPage.fillRichTextElement(containerElement.$(".tox-edit-area__iframe").shouldBe(Condition.visible), task.details);
        return this;
    }
}