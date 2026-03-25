package com.amag.easyquote.at.ui.steps;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.ProfilePage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.en.When;
import java.util.List;
/*
 * Profile page specific steps
 *
 * @author Evgeniy Hraichonak
 * @date   25/02/2023
 */
public class ProfileSteps extends BaseSteps {


    @When("^UI: User changes password$")
    public static void user_changes_password() {
        String curPWD=CommonSteps.currentPassword.get();
        String newPWD=curPWD.equalsIgnoreCase(PropertiesHelper.getPropValue("defaultUserPassword"))?
                PropertiesHelper.getPropValue("altUserPassword"):PropertiesHelper.getPropValue("defaultUserPassword");
        BasicPage.getPage(ProfilePage.class).changePassword(curPWD,newPWD);
        CommonSteps.waitForNotification("success", LocalizationHelper.getLocValue("PROFILE.UPDATED"));
    }

    @When("^UI: User sets  notification settings$")
    public static void user_sets_notification_settings(String notificationSettings) {
        List<String> notificationSettingsList= JSONHelper.parseJsonStringToList(processParameter(notificationSettings));
        BasicPage.getPage(ProfilePage.class).setNotificationSettings(notificationSettingsList);
        CommonSteps.waitForNotification("success", LocalizationHelper.getLocValue("PROFILE.UPDATED"));
    }

    @When("^UI: User reset email notification settings$")
    public static void user_resets_email_notification_settings() {
        Selenide.$("input[formcontrolname='email_notif']").setSelected(true);
        Selenide.$("input[formcontrolname='email_notif']").setSelected(false);

    }
}