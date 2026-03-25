package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.api.entities.Appointment;
import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.ui.modules.appointment.ViewAppointmentDialog;
import com.amag.easyquote.at.ui.modules.sidebar.AppointmentsModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.AppointmentsRESTHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;

import java.util.HashMap;

public class AppointmentSteps extends BaseSteps {


    @When("^UI: The user creates appointment")
    public static void the_user_creates_appointment(String appointmentDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(appointmentDetails));
        Appointment testAppointment=new Appointment(parameterMap);
        CreateWWQuoteCommonPage page=BasicPage.getPage(CreateWWQuoteCommonPage.class);
        page.openTopTab(LocalizationHelper.getLocValue("OPP.TAB.APPOINTMENTS"));
        page.waitForPageLoaded();
        new AppointmentsModule().addAppointment(testAppointment);
        BasicPage.waitForSpinnerDisappears();
        //TODO: get rid of sleeps
        waitForTimeout(1);
        addCurrentEntity(testAppointment); }

    @When("^UI: The user creates (opportunity|quote|rescue quote|company) appointment with attributes$")
    public static void the_user_creates_the_opportunity_appointment(String objType, String appointmentDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(appointmentDetails));
        parameterMap.put("sales_unit_id", BasicEntity.salesUnitId);
        if (objType.contains("rescue")) {
            parameterMap.put("model_has_appointment", new HashMap<String,
                    String>() {{
                put("id", getCurrentQuote().id);
                put("type", "Quote");
            }});
        }else if (objType.contains("company")){
            parameterMap.put("model_has_appointment", new HashMap<String,
                    String>() {{
                put("id", EntityRESTHelper.getEntityIdByText(BasicEntity.BasicEntityTypeEnum.COMPANY,BaseSteps.commonCompanyName));
                put("type", "Company");
            }});
        }
        else{
            parameterMap.put("model_has_appointment", new HashMap<String,
                    String>() {{
                put("id", getCurrentOpportunity().id);
                put("type", "Opportunity");
            }});
        }
        ValidatableResponse resp= AppointmentsRESTHelper.createOpportunityAppointment(parameterMap);
        Appointment testAppointment=new Appointment(parameterMap);
        addCurrentEntity(testAppointment); }


    @When("^UI: The user verifies appointment details$")
    public static void the_user_verifies_appointment(String appointmentDetails) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(appointmentDetails));
        new ViewAppointmentDialog(parameterMap.get("Subject").toString()).verifyAppointmentDetails(parameterMap);
    }

    @When("^UI: The user updates appointment \"(.*)\" with attributes")
    public static void the_user_update_appointment(String name, String details) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(details));
        Appointment testAppointment=new Appointment(parameterMap);
        BasicPage.getPage(CreateWWQuoteCommonPage.class).openTopTab(LocalizationHelper.getLocValue("OPP.TAB.APPOINTMENTS"));
        new AppointmentsModule().editAppointment(name,testAppointment);
        BasicPage.waitForSpinnerDisappears();
        //TODO:get rid of sleeps
        waitForTimeout(1);
        addCurrentEntity(testAppointment); }


}
