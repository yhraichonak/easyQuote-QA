package com.amag.easyquote.at.ui.modules.sidebar;

import com.amag.easyquote.at.api.entities.Task;
import com.amag.easyquote.at.ui.modules.task.CreateTaskDialog;
import com.amag.easyquote.at.ui.modules.task.ModifyTaskDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class TasksModule
{
    public TasksModule(){}
    public TasksModule addTask(Task task){
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
        new CreateTaskDialog().fillTaskDetails(task).doAdd();
        return this;
    }

    public TasksModule editTask(String origName, Task task){
        BasicPage.getDataTable().clickRowMenu(origName,LocalizationHelper.getLocValue("COMMON.MODIFY"));
        new ModifyTaskDialog(origName).fillTaskDetails(task).doUpdate();
        return this;
    }
}
