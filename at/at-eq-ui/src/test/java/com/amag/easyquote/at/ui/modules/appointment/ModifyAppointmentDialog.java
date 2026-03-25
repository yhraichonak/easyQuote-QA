package com.amag.easyquote.at.ui.modules.appointment;

import com.amag.easyquote.at.api.entities.Appointment;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

public class ModifyAppointmentDialog extends BaseDialog {
    AppointmentInfoModule appointmentInfoModule;

    public ModifyAppointmentDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, "Appointment")));
        appointmentInfoModule = new AppointmentInfoModule(dialogElement.find("form"));
    }

    public ModifyAppointmentDialog(SelenideElement dialog) {
        this.dialogElement = dialog;
        appointmentInfoModule = new AppointmentInfoModule(dialogElement.find("form"));
    }

    public ModifyAppointmentDialog fillAppointmentDetails(Appointment appointment) {
        appointmentInfoModule.fillAppointmentDetails(appointment);
        return this;
    }

    public void doClose() {
        clickButton(LocalizationHelper.getLocValue("COMMON.CLOSE"));
    }
    public void doUpdate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}