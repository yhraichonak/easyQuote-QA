package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.io.File;

import static com.codeborne.selenide.Selenide.$;

public class UploadDataPage extends BasicPage {
    static public UploadDataPage getPage() {
        return getPage(UploadDataPage.class, false);
    }

    static String url = "/worldwide/upload-opportunities";
    static String LABELED_INPUT_XPATH_SELECTOR_TEMPATE = ".//label[contains(@class, 'col-form-label') and contains(.,'%s')]/..//input[@type='file']";

    static public UploadDataPage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("//div[contain(@class,'card-header') and contains(.,'Upload Data')]").shouldBe(Condition.visible);
    }

    public UploadDataPage uploadAccountsFile(File accountsFile) {
        if (accountsFile !=null) {
            $(By.xpath(String.format(LABELED_INPUT_XPATH_SELECTOR_TEMPATE, "Accounts"))).uploadFile(accountsFile);
        }
        return this;
    }

    public UploadDataPage uploadContactsFile(File contactsFile) {
        if (contactsFile!=null) {
            $(By.xpath(String.format(LABELED_INPUT_XPATH_SELECTOR_TEMPATE, LocalizationHelper.getLocValue("QUOTE.ADD.CONTACTS")))).uploadFile(contactsFile);
        }
        return this;
    }

    public UploadDataPage uploadOpportunitiesFile(File opportunitiesFile) {
        $(By.xpath(String.format(LABELED_INPUT_XPATH_SELECTOR_TEMPATE, LocalizationHelper.getLocValue("WW.OPPORTUNITIES")))).uploadFile(opportunitiesFile);
        return this;
    }

    public void uploadData(File accountsFile, File contactsFile, File opportunitiesFile) {
        uploadAccountsFile(accountsFile);
        uploadContactsFile(contactsFile);
        uploadOpportunitiesFile(opportunitiesFile);
        clickButton(LocalizationHelper.getLocValue("COMMON_EXTRA.UPLOAD_DATA"));
    }

}
