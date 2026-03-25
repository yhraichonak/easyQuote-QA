package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Task;
import com.amag.easyquote.at.ui.modules.sidebar.TasksModule;
import com.amag.easyquote.at.ui.modules.task.ViewTaskDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.amag.easyquote.at.utils.rest.TasksRESTHelper;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import java.util.HashMap;

public class TaskSteps extends BaseSteps {


    @When("^UI: The user creates task")
    public static void the_user_creates_attachment(String assetDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(assetDetails));
        Task testTask=new Task(parameterMap);
        BasicPage.getPage(CreateWWQuoteCommonPage.class).openTopTab(LocalizationHelper.getLocValue("OPP.TAB.TASKS"));
        new TasksModule().addTask(testTask);
        BasicPage.waitForSpinnerDisappears();
        Selenide.sleep(2000);
        addCurrentEntity(testTask); }

    @When("^UI: The user creates (opportunity|quote|rescue quote|company) task with attributes$")
    public static void the_user_creates_the_opportunity_task(String objectType, String taskDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(taskDetails));
        parameterMap.put("sales_unit_id", BasicEntity.salesUnitId);
        if (objectType.contains("rescue")){
            parameterMap.put("taskable", new HashMap<String,
                    String>() {{
                put("id", currentQuotes.get().get(0).id);
                put("type", "Quote");
            }});
        }else if (objectType.contains("company")){
            parameterMap.put("taskable", new HashMap<String,
                    String>() {{
                put("id", EntityRESTHelper.getEntityIdByText(BasicEntity.BasicEntityTypeEnum.COMPANY,BaseSteps.commonCompanyName));
                put("type", "Company");
            }});
        }
        else {
            parameterMap.put("taskable", new HashMap<String,
                    String>() {{
                put("id", getCurrentOpportunity().id);
                put("type", "Opportunity");
            }});
        }

       ValidatableResponse resp= TasksRESTHelper.createOpportunityTask(parameterMap);
       Task testTask=new Task(parameterMap);
       addCurrentEntity(testTask); }

    @When("^UI: The user verifies task details$")
    public static void the_user_verifies_task(String taskDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(taskDetails));
        new ViewTaskDialog(parameterMap.get(LocalizationHelper.getLocValue("TASK.NAME")).toString()).verifyTaskDetails(parameterMap);
    }

    @When("^UI: The user updates task \"(.*)\" with attributes")
    public static void the_user_update_task(String taskName, String taskDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(taskDetails));
        Task testTask=new Task(parameterMap);
        BasicPage.getPage(CreateWWQuoteCommonPage.class).openTopTab(LocalizationHelper.getLocValue("OPP.TAB.TASKS"));
        new TasksModule().editTask(taskName,testTask);
        BasicPage.waitForSpinnerDisappears();
        Selenide.sleep(1000);
        addCurrentEntity(testTask); }
}
