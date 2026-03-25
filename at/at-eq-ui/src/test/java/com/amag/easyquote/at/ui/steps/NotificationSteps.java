package com.amag.easyquote.at.ui.steps;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.NotificationsPage;
import com.amag.easyquote.at.utils.GmailClient;
import com.amag.easyquote.at.utils.rest.NotificationsRESTHelper;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.google.api.services.gmail.model.Message;
import io.cucumber.java.en.Given;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import java.util.Arrays;
import java.util.stream.Collectors;

public class NotificationSteps extends BaseSteps {
    @Given("^User verifies notification \"(.*)\" appears$")
    public static void verifyNotificationAppears(String notification) {
        BasicPage.getPage().getSystemNotifications().shouldHave(CollectionCondition.texts(notification));
    }

    @Given("^REST: User is marks all notifications as read$")
    public static void mark_notification_read() {
        NotificationsRESTHelper.markAllAsRead(BaseSteps.getCurrentUser().authToken);
    }

    @Given("^User opens all notifications page$")
    public static void openNotificationsPage() {
        BasicPage.getPage().openViewAllNotificationsPage();
    }

    @Given("^User marks all notifications as read$")
    public static void markAllAsRead() {
        BasicPage.getPage().markAllNotificationsAsRead();
    }

    @Given("^User deletes all notifications")
    public static void deleteAllNotification() {
        BasicPage.getPage().deleteAllNotifications();
    }

    @Given("^User verifies notification \"(.*)\" (exists|doesn't exist)$")
    public static void verifyNotification(String notification, String exists) {
        notification=processParameter(notification);
        if (exists.equalsIgnoreCase("exists")) {
            if (notification.contains("matches:"))
                MatcherAssert.assertThat(BasicPage.getPage().getSystemNotifications().texts().toString(), Matchers.matchesPattern(notification.replace("matches:","")));
            else
                MatcherAssert.assertThat(BasicPage.getPage().getSystemNotifications().texts().toString(), Matchers.containsString(notification));
        }
        else if (exists.equalsIgnoreCase("doesn't exist")) {
            if (notification.contains("matches:"))
                BasicPage.getPage().getSystemNotifications().filter(Condition.matchText(notification.replace("matches:",""))).shouldBe(CollectionCondition.empty);
            else
                BasicPage.getPage().getSystemNotifications().filter(Condition.text(notification)).shouldBe(CollectionCondition.empty);
        }
    }

    @Given("^User verifies that unread notifications list is (not empty|empty)")
    public static void verifyEmptyUnreadNotification(String isEmpty) {
     NotificationsPage.getPage().getUnreadNotifications().shouldHave(
             isEmpty.equalsIgnoreCase("empty")?
                     CollectionCondition.size(0):
                     CollectionCondition.sizeGreaterThan(0));
    }

    @Given("^User verifies that notifications list is (not empty|empty)")
    public static void verifyEmptyNotification(String isEmpty) {
        if (isEmpty.equalsIgnoreCase("empty")) NotificationsPage.getPage().getNotifications().texts().toString().contains("No data found");
        else NotificationsPage.getPage().getNotifications().shouldHave(CollectionCondition.sizeGreaterThan(0));
    }
    @Given("^User verifies email notification \"(.*)\" with subject \"(.*)\" (exists|doesn't exist)$")
    public static void verifyEmail(String notification,String subject, String exists) {
        Selenide.sleep(2);
        notification = processParameter(notification);
        if (exists.equalsIgnoreCase("exists")) {
            Message msg = GmailClient.getInstance().waitForMessageWithText(subject, 60);
            CommonSteps.commonMails.set(Arrays.asList(GmailClient.getInstance().getMessageAttributesById(msg.getId())));
            String messagesContents=CommonSteps.commonMails.get().stream().map(it->it.get("content")).collect(Collectors.toList()).toString();
            if (notification.contains("matches:")){
                MatcherAssert.assertThat(messagesContents, Matchers.matchesPattern(notification.replace("matches:","")));
            }else {
                MatcherAssert.assertThat(messagesContents, Matchers.containsString(notification));
            }
        } else if (exists.equalsIgnoreCase("doesn't exist")) {
            try {
                GmailClient.getInstance().waitForMessageWithText(subject, 10);
            } catch (AssertionError er) {
                if (!er.getLocalizedMessage().contains("There are no emails with subject")) throw er;
                return;
            }
            throw new AssertionError("User was able to receive email wth text [" + notification + "]");
        }
    }

    @Given("^User verifies email notification \"([^\"]*)\" (exists|doesn't exist)$")
    public static void verifyEmail(String notification, String exists) {
        notification=processParameter(notification);
        verifyEmail(notification,notification,exists);
    }

    @Given("^Clear test mailbox$")
    public static void clearMailbox() {
        GmailClient.getInstance().markAllAsRead();
    }

}