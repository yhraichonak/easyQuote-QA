package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.ui.modules.FooterModule;
import com.amag.easyquote.at.ui.modules.LabeledInput;
import com.amag.easyquote.at.ui.modules.TableModule;
import static com.amag.easyquote.at.utils.LocalizationHelper.*;

import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.*;
import com.google.common.io.Files;
import io.qameta.allure.Attachment;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Selenide.*;

public class BasicPage {
    public final static String LABELED_TABLE_SELECTOR = ".//label[contains(.,'%s')]/..//table | .//div[contains(@class,'card-header') and contains(.,'%<s') ]/..//table|.//app-compnay-contacts[contains(.,'%<s')]/*/table |.//app-compnay-addresses[contains(.,'%<s')]/*/table ";
    public FooterModule footer;
    public static int FILL_FORM_TIMEOUT=500;
    public static BasicPage pageInstance = null;
    public static Map<Class<? extends BasicPage>, BasicPage> pageInstances = new HashMap<>();
    static public <T extends BasicPage> T getPage(Class<T> targetClass, boolean reInit) {
        try {
            if (reInit || (pageInstances.get(targetClass) == null)) {
                pageInstances.put(targetClass, targetClass.newInstance());
            }
        } catch (Throwable t) {
            throw new RuntimeException("Unable to initialize instance of " + targetClass);
        }
        return targetClass.cast(pageInstances.get(targetClass));
    }

    static public BasicPage getPage() {

        if ((pageInstance == null)) {
            pageInstance = new BasicPage();
        }

        return pageInstance;
    }

    static public <T extends BasicPage> T getPage(Class<T> targetClass) {
        return getPage(targetClass, false);
    }

    public static void fillInputElement(SelenideElement targetElement, Object value) {
        if (value != null) {
            if (value.toString().isEmpty()) {
                targetElement.scrollIntoView(false).val(" ");
                targetElement.sendKeys(Keys.BACK_SPACE);
            } else {
                if (!targetElement.val().equalsIgnoreCase(value.toString())) {
                    targetElement.val(value.toString());
                }
                ;
            }
            sleep(FILL_FORM_TIMEOUT);
        }
    }

    public static void fillElement(SelenideElement targetElement, Object value) {
        if (targetElement.getTagName().equalsIgnoreCase("input")) {
            if (targetElement.getAttribute("type").equalsIgnoreCase("text")) fillInputElement(targetElement, value);
            else targetElement.setSelected((Boolean) value);
        } else fillSelectElement(targetElement, value);
    }

    public static void fillElementFromContainer(SelenideElement containerElement, Object value) {
       ElementsCollection inputElements=containerElement.findAll("input[type='text']");
       if (inputElements.isEmpty()){
           throw new RuntimeException("Additional implementation required for non-input controls");
       }
       fillElement(inputElements.first(),value);
    }
    public void fillInputElementByTitle(SelenideElement containerElement, String title, String value) {
        if (title.contains("contains:"))
            fillInputElement(containerElement.find(By.xpath(".//label[contains(.,\"" + title.replace("contains:","") + "\")]/following-sibling::input[1]")), value);
        else if (title.contains("matches:")) {
            String titleRegexp = title.replace("matches:", "");
            SelenideElement controlElement=containerElement.findAll(By.xpath(".//label[contains(@class,'control-label')]")).stream().filter(it->it.text().matches(titleRegexp)).findFirst().get();
            fillInputElement( controlElement.find(By.xpath(".//following-sibling::input[1]")), value);
        }
        else
            fillInputElement(containerElement.find(By.xpath(".//label[.=\"" + title + "\"]/following-sibling::input[1]")), value);
    }
    public void fillInputElementByTitle(String title, String value) {
        fillInputElement($(By.xpath(".//label[.='" + title + "']/following-sibling::input[1]")), value);
    }
    public SelenideElement findElementByTitle(SelenideElement containerElement, String title) {
        return findElementByTitle(containerElement, title, "following");
    }

    public SelenideElement findElementByTitle(SelenideElement containerElement, String title, String siblingType) {
        By locator;
        if(title.contains("contains:")) {
            title = title.replace("contains:", "");
            locator = By.xpath(
                    ".//label[contains(.,\"" + title + "\")]/" + siblingType + "-sibling::input[1] | " +
                            ".//label[contains(.,\"" + title + "\")]/" + siblingType + "-sibling::textarea[1]");
        }else if (title.contains("matches:")){
            String titleRegexp = title.replace("matches:", "");
            return containerElement.findAll(By.xpath(".//label[contains(@class,'control-label')]")).stream().filter(it->it.text().matches(titleRegexp)).findFirst().get()
                    .find(By.xpath(  ".//" + siblingType + "-sibling::input[1] "));
        }
        else
            locator=By.xpath(
                    ".//label[.=\"" + title + "\"]/" + siblingType + "-sibling::input[1] | " +
                            ".//label[.=\"" + title + "\"]/" + siblingType + "-sibling::textarea[1]");
        return (containerElement==null)? $(locator): containerElement.find(locator);
    }

    public void fillTextareaElementByTitle(SelenideElement containerElement, String title, String value) {
        fillInputElement(containerElement.find(By.xpath(".//label[.='" + title + "']/..//textarea")), value);
    }

    public static void fillSelectElement(SelenideElement targetElement, Object value) {
        fillSelectElement(targetElement, value, false);
    }

    public static void fillSelectElement(SelenideElement targetElement, Object value, Boolean forcibly) {
        if (value != null) {
            if (forcibly || (!targetElement.getText().equalsIgnoreCase(value.toString()))) {
              if (value instanceof Collection) {
                  for (String user: (Collection<String>)value) {
                      targetElement.scrollIntoView(false).find("input").click();
                      $$("ng-dropdown-panel .ng-option-label").findBy(Condition.exactText(user)).click();
                  }
              }else{
                  try {
                      targetElement.scrollIntoView(false).find("input").click();
                      $$("ng-dropdown-panel .ng-option-label").findBy(Condition.exactText(value.toString())).click();
                  }catch (Throwable ex){
                      sleep(FILL_FORM_TIMEOUT);
                      targetElement.parent().click();
                      targetElement.find("input").click();
                      $$("ng-dropdown-panel .ng-option-label").findBy(Condition.exactText(value.toString())).click();
                  }
              }
              sleep(FILL_FORM_TIMEOUT);
            }
        }
    }
    public static void fillRichTextElement(SelenideElement targetElement, Object value) {
        fillRichTextElement(targetElement, value, false);
    }
    public static void fillRichTextElement(SelenideElement targetElement, Object value, Boolean forcibly) {
        if (value != null) {
            if (targetElement.getTagName().equalsIgnoreCase("iframe")) {
                Selenide.switchTo().frame(targetElement);
                if (forcibly || (!$(".mce-content-body").getText().equalsIgnoreCase(value.toString()))) {
                    $(".mce-content-body").click();
                    Selenide.sleep(500);
                    $(".mce-content-body").sendKeys(value.toString());
                }
                Selenide.switchTo().defaultContent();
            }else{
                if (forcibly || (!targetElement.getText().equalsIgnoreCase(value.toString()))) {
                 targetElement.sendKeys(value.toString());
                }
            }
        }
    }

    public void verifyElementText(SelenideElement targetElement, String expectedValue) {
        targetElement.scrollIntoView(false);
        if (expectedValue != null) {
            if (expectedValue.startsWith("matches:")) {
                targetElement.shouldHave(Condition.matchText(expectedValue.replace("matches:","(?m)")));
            }else{
                targetElement.shouldHave(Condition.text(expectedValue));
            }
        }
    }

    public void verifyElementValue(SelenideElement targetElement, String expectedValue) {
        targetElement.scrollIntoView(false);
        if (expectedValue != null) {
            if (expectedValue.equalsIgnoreCase("true") || expectedValue.equalsIgnoreCase("false")) {
                targetElement.shouldBe(expectedValue.equalsIgnoreCase("true") ? Condition.selected : Condition.not(Condition.selected));
            } else {
                if (expectedValue.startsWith("matches:")) {
                    targetElement.shouldHave(Condition.attributeMatching("value",expectedValue.replace("matches:","(?m)")));
                }else{
                    targetElement.shouldHave(Condition.value(expectedValue));
                }
            }
        }
    }

    public void fillCheckboxElementByTitle(SelenideElement containerElement, String title, boolean value) {
        if (title.contains("matches")) {
            String titleRegexp = title.replace("matches:", "");
            containerElement.findAll(By.xpath(".//label[contains(@class,'control-label')]")).stream().
                    filter(it -> it.text().matches(titleRegexp)).findFirst().get().sibling(0).setSelected(value);
        } else {

            containerElement.find(By.xpath(".//label[.='" + title + "']/preceding-sibling::input[@type='checkbox'][1] | .//label[.='" + title + "']/following-sibling::input[@type='checkbox'][1]"))
                    .scrollIntoView(false).setSelected(value);
        }
    }

    public static TableModule getDataTable() {
        return new TableModule($("table.table-responsive-lg,.table-responsive>table.table,table.table-stripe,table.table").shouldBe(Condition.visible));
    }
    public static SelenideElement getDataTableSearch() {
        return Selenide.$("input[placeholder='"+ getLocValue("COMMON.QUICK_SEARCH") +"']");
    }

    public static SelenideElement getDataTableSearch(SelenideElement container) {
        return container.$("input[placeholder='"+ getLocValue("COMMON.QUICK_SEARCH") +"']");
    }

    public ElementsCollection getSystemNotifications() {
        SelenideElement notificationIcon= Selenide.$("button[name='notifications']").shouldBe(Condition.visible);
        notificationIcon.shouldBe(Condition.visible).click();
        return notificationIcon.sibling(0).findAll(".notification-dropdown>a");
    }
    public NotificationsPage openViewAllNotificationsPage() {
        SelenideElement notificationIcon= Selenide.$("button[name='notifications']").shouldBe(Condition.visible);
        notificationIcon.shouldBe(Condition.visible).click();
        notificationIcon.sibling(0).find("a.all").click();
        return getPage(NotificationsPage.class);
    }
    public void markAllNotificationsAsRead() {
        Selenide.$(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("NOTIFICATION.READ_ALL")+"')]")).click();
    }
    public void deleteAllNotifications() {
        Selenide.$(By.xpath(".//button[contains(.,'"+LocalizationHelper.getLocValue("NOTIFICATION.DELETE_ALL")+"')]")).click();
    }
    public static TableModule getDataTable(SelenideElement relativeElement) {
        if (relativeElement.$$("table.table").find(Condition.visible)==null){
            //TODO: GEd rid of hardcoded timeouts
            Selenide.sleep(1000);
        }
        return new TableModule(relativeElement.$$("table.table").find(Condition.visible));
    }

    public LabeledInput getLabeledInput(String label) {
        return new LabeledInput(label);
    }

    public SelenideElement getLabeledForm(String label) {
        int index=0;
        String [] labelParts=label.split("\\[");
        label=labelParts[0];
        if (labelParts.length>1){
            index=Integer.parseInt(labelParts[labelParts.length-1].split("\\]")[0]);
        }
            return Selenide.$$(By.xpath(".//div[contains(@class,'form-group')]/label[.='" + label + "']/.. | " +
                    ".//div[contains(@class,'form-group')]//span[.='" + label + "']/../.. ")).get(index);
    }
    public SelenideElement getLabeledForm(String label, Boolean isLast) {
        int index=0;
        String [] labelParts=label.split("\\[");
        label=labelParts[0];
        if (labelParts.length>1){
            index=Integer.parseInt(labelParts[labelParts.length-1].split("\\]")[0]);
        }
       ElementsCollection result= Selenide.$$(By.xpath(".//div[contains(@class,'form-group')]/label[.='" + label + "']/.. | " +
                ".//div[contains(@class,'form-group')]//span[.='" + label + "']/../.. "));
        return isLast?result.last():result.first();
    }
    public SelenideElement getLabeledForm(SelenideElement container, String label) {
        int index=0;
        String [] labelParts=label.split("\\[");
        label=labelParts[0];
        if (labelParts.length>1){
            index=Integer.parseInt(labelParts[labelParts.length-1].split("\\]")[0]);
        }
        return container.$$(By.xpath(".//div[contains(@class,'form-group')]/label[.='" + label + "']/.. | " +
                ".//div[contains(@class,'form-group')]//span[.='" + label + "']/../.. ")).get(index);
    }
    public SelenideElement getBoldCol(String label) {
        int index=0;
        String [] labelParts=label.split("\\[");
        label=labelParts[0];
        if (labelParts.length>1){
            index=Integer.parseInt(labelParts[labelParts.length-1].split("\\]")[0]);
        }
        return Selenide.$$(By.xpath(".//span[contains(@class,'bold') and contains(., '" + label + "')]/.. ")).get(index).sibling(0);
    }
    public SelenideElement getBlueCol(String label) {
        int index=0;
        String [] labelParts=label.split("\\[");
        label=labelParts[0];
        if (labelParts.length>1){
            index=Integer.parseInt(labelParts[labelParts.length-1].split("\\]")[0]);
        }
        return Selenide.$$(By.xpath(".//span[contains(@class,'blue') and .= '" + label + "']/.. ")).get(index).sibling(0);
    }
    public SelenideElement getLabeledForm(String label, int index) {

        return Selenide.$$(By.xpath(".//div[contains(@class,'form-group')]/label[.='" + label + "']/.. | " +
                ".//div[contains(@class,'form-group')]//span[.='" + label + "']/../.. ")).get(index);
    }

    public BasicPage waitForPageLoaded() {
        footer = new FooterModule();
        footer.element.shouldBe(Condition.visible, Duration.ofSeconds(10));
        return this;
    }

    public void waitForNotification(boolean isError, String message) {
        $(By.xpath(".//div[contains(@class, 'toast-" + (isError ? "error" : "success") + "') and contains(., \"" + message + "\")]")).shouldBe(Condition.visible);
    }

    public void waitForNotification(boolean isError, String message,int timeout) {
        $(By.xpath(".//div[contains(@class, 'toast-" + (isError ? "error" : "success") + "') and contains(., \"" + message + "\")]"))
                .shouldBe(Condition.visible,Duration.of(timeout, ChronoUnit.SECONDS));
    }

    public void waitForNotification(boolean isError) {
        $(By.xpath(".//div[contains(@class, 'toast-" + (isError ? "error" : "success") + "') ]")).shouldBe(Condition.visible);
    }

    public void waitForNotificationPanel(String message) {
        $$("div.alert-danger").findBy(Condition.text(message)).shouldBe(Condition.visible);
    }

    public void clickTab(String tabName) {
        $(By.xpath(".//div[@role='tab' and contains(.,'" + tabName + "')]")).click();
    }


    public static void waitForLoadedForNTimes(int n) {
        for (int i = 0; i < n; i++) {
            try {
                waitForSpinnerDisappears();
            } catch (Throwable t) {
                if (i == (n - 1)) {
                    throw new AssertionError("Page loading was not completed after " + (n) + " attempts");
                }
            }
            Selenide.sleep(200);
        }
    }

    public static void waitForSpinnerDisappears() {
        $(".overlay-spinner").shouldBe(Condition.not(Condition.visible), Duration.ofSeconds(30));
    }
    
    public static void waitForButtonSpinnerDisappears() {
      $( ".fa.fa-spinner" ).shouldNotBe( Condition.visible );
    }

    public static void waitForProgressbarDisappears() {
        $("progressbar").shouldBe(Condition.not(Condition.visible));

    }

    public static void waitUntilJsLoaded() {
        new WebDriverWait(WebDriverRunner.driver().getWebDriver(), 10)
                .until(jsIsLoaded());
    }

    public static ExpectedCondition<Boolean> jsIsLoaded() {
        return driver -> Selenide.executeJavaScript("return document.readyState").equals("complete");
    }

    @Attachment(type = "image/png")
    public static byte[] screenshot(WebDriver driver)/* throws IOException */ {
        try {
            File screen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            return Files.toByteArray(screen);
        } catch (IOException e) {
            return null;
        }
    }

    public BasicPage toggleUserMenu(Boolean isVisible) {
        if ($$(".list-group-item.list-group-item-action").findBy(Condition.matchText(".*("+LocalizationHelper.getLocValue("COMMON_EXTRA.LOGOUT")+"|Logout).*")).isDisplayed() != isVisible) {
            $$(By.cssSelector("button[name='user']")).last().click();
            $$(".list-group-item.list-group-item-action").findBy(Condition.matchText(".*("+LocalizationHelper.getLocValue("COMMON_EXTRA.LOGOUT")+"|Logout).*")).shouldBe(Condition.visible);
        }
        return this;
    }

    public void logout() {
        toggleUserMenu(true);
        $$(".list-group-item.list-group-item-action").findBy(Condition.matchText(".*("+ LocalizationHelper.getLocValue("COMMON_EXTRA.LOGOUT") +"|Logout).*")).click();
    }

    public void navigateTreeView(String navPath) {
        SelenideElement result = $("ul[role='menu']");
        for (String treeItem : navPath.split(">")) {
            result = expandTreeViewItem(result, treeItem);
        }
    }

    public SelenideElement expandTreeViewItem(SelenideElement rootElement, String strText) {
        SelenideElement treeElement = rootElement.find(By.xpath(".//div[contains(@class,'MuiListItemText-root') and contains(.,'" + strText + "')] "));
        if (treeElement.parent().getAttribute("class").contains("MuiListItem-button")) {
            if (!treeElement.parent().getAttribute("class").contains("expanded")) {
                treeElement.parent().find(".MuiSvgIcon-root").scrollIntoView(true).click();
            }
            return treeElement.parent().find(By.xpath("./following-sibling::ul[@role='menu']"));
        } else {
            treeElement.scrollIntoView(true).click();
            return treeElement;
        }
    }

    public BasicPage refresh() {
        Selenide.refresh();
        return this;
    }

    public BasicPage switchToNewTab() {
        Selenide.sleep(500);
        Selenide.switchTo().window(WebDriverRunner.getWebDriver().getWindowHandles().size()-1);
        return this;
    }

    public SelenideElement getTopPanelButton() {
        return $$(".MuiTabs-root button.MuiButtonBase-root").findBy(Condition.cssClass("Mui-selected"));
    }

    public static SelenideElement getButton(String buttonText) {
        return getButton(null, buttonText);
    }

    public static SelenideElement getButton(SelenideElement container, String buttonText) {
        By buttonSelector;
        boolean exactMatch=false;
        if (buttonText.startsWith("exact:")) {
            buttonText=buttonText.replace("exact:","");
            exactMatch=true;
        }
        buttonSelector = By.xpath(((container != null) ? "." : "") + "//button[contains(.,\"" + buttonText + "\") or contains(.,\"" + buttonText.toUpperCase() + "\") or contains(.,\"" + buttonText.toLowerCase() + "\") or contains(.,\"" + buttonText.substring(0, 1).toUpperCase() + buttonText.substring(1).toLowerCase() + "\")]");
        SelenideElement result;
        String buttonTitle=buttonText;
        if (exactMatch)
        {
           result= ((container != null) ? container.$$(buttonSelector) : $$(buttonSelector)).stream().filter(t->t.getText().trim().equalsIgnoreCase(buttonTitle)).findFirst().orElse(null);
        }else {
            result = ((container != null) ? container.$$(buttonSelector) : $$(buttonSelector)).find(Condition.visible);
        }
        if (result == null) {
            throw new AssertionError("Not able to get pipeline button [" + buttonText + "]");
        }
        return result;
    }

    public static void clickButton(String buttonText) {
        clickButton(null, buttonText);
    }

    public static void clickButton(SelenideElement container, String buttonText) {
        int attempts = 3;
        buttonText= CommonSteps.processParameter(buttonText);
        SelenideElement result = getButton(container, buttonText);
        for (int i = 0; i < attempts; i++) {
            try {
                result.scrollIntoView(false);
                sleep(500);
               result.click();
                break;
            } catch (Throwable t) {
                if (i==attempts-1) throw new RuntimeException("Unable to click on button ["+buttonText+"]", t);
                Selenide.sleep(500);
            }

        }
    }

    public static SelenideElement getActiveTab() {
        return $("*.MuiTab-root.Mui-selected");
    }
    
    public static String getLabeledValue( String p_label ) {
      return $( By.xpath( "//label[contains(@class,'control-label') and contains(.,'" + p_label + "')]/following-sibling::*" ) ).text();
    }
    
    public static String getBoldLabeledValue( String p_label ) {
      return $( By.xpath( "//label[contains(@class,'bold') and contains(.,'" + p_label + "')]/following-sibling::*[not(self::br)]" ) ).text();
    }

}
