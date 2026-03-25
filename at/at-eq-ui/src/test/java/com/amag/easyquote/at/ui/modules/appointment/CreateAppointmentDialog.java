package com.amag.easyquote.at.ui.modules.appointment;

import com.amag.easyquote.at.api.entities.Appointment;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

public class CreateAppointmentDialog extends BaseDialog {
    AppointmentInfoModule appointmentInfoModule;

    public CreateAppointmentDialog() {
        this.dialogElement = Selenide.$(By.xpath(String.format(MODAL_BY_HEADER_TEMPLATE, LocalizationHelper.getLocValue("COMMON.CREATE")))).shouldBe(Condition.visible);
        appointmentInfoModule = new AppointmentInfoModule(dialogElement.find("form"));
    }

    public CreateAppointmentDialog fillAppointmentDetails(Appointment appointment) {
        appointmentInfoModule.fillAppointmentDetails(appointment);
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