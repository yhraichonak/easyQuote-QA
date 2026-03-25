package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.List;

import static com.codeborne.selenide.Selenide.$;

public class ProfilePage extends BasicPage {
    static String url = "/profile";

    static public ProfilePage getPage() {
        return getPage(ProfilePage.class, false);
    }

    static public ProfilePage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-profile").shouldBe(Condition.visible);
    }

    public void changePassword(String oldPassword, String newPassword){
        Selenide.$("input#change_password").setSelected(true);
        Selenide.$("input#current_password").setValue(oldPassword);
        Selenide.$("input#new-password").setValue(newPassword);
        Selenide.$("input#password_confirmation").setValue(newPassword);
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }

      public void setNotificationSettings(List<String> notificationSettingsList){
          for (String notificationSetting: notificationSettingsList){
              SelenideElement containerElement;
              String [] notificationOptions=notificationSetting.split(":");
              containerElement= Selenide.$("tbody[formgroupname='notification_settings']");
              if (notificationOptions.length==4){
                  containerElement=containerElement.findAll("tr").findBy(Condition.text(notificationOptions[0]));
                  containerElement=containerElement.findAll(By.xpath("following-sibling::*")).findBy(Condition.text(notificationOptions[1]));
                  containerElement.find("input[formcontrolname='"+notificationOptions[2]+"']").setSelected(notificationOptions[3].equalsIgnoreCase("true"));
              }else if (notificationOptions.length==3){
                  containerElement=containerElement.findAll("tr").findBy(Condition.text(notificationOptions[0]));
                  containerElement.find("input[formcontrolname='"+notificationOptions[1]+"']").setSelected(notificationOptions[2].equalsIgnoreCase("true"));
              }
          }
          BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
      }
}
