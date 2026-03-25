package com.amag.easyquote.at.ui.modules.sidebar;

import com.amag.easyquote.at.api.entities.Appointment;
import com.amag.easyquote.at.ui.modules.appointment.CreateAppointmentDialog;
import com.amag.easyquote.at.ui.modules.appointment.ModifyAppointmentDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;

public class AppointmentsModule
{
    public AppointmentsModule(){}
    public AppointmentsModule addAppointment(Appointment appointment){
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
        new CreateAppointmentDialog().fillAppointmentDetails(appointment).doAdd();
        return this;
    }

    public AppointmentsModule editAppointment(String origName, Appointment appointment){
        BasicPage.getDataTable().clickRowMenu(origName,LocalizationHelper.getLocValue("COMMON.MODIFY"));
        new ModifyAppointmentDialog(Selenide.$("modal-container")).fillAppointmentDetails(appointment).doUpdate();
        return this;
    }
}
