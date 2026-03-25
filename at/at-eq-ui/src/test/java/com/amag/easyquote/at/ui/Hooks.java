package com.amag.easyquote.at.ui;


import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Quote;
import com.amag.easyquote.at.api.steps.BaseSteps;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.rescue.quotes.CreateRescueCreateCustomerStepPage;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.amag.easyquote.at.utils.rest.RescueQuotesRESTHelper;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.FileDownloadMode;
import com.codeborne.selenide.Screenshots;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;


/*
 *Common Cucumber hooks. Actions related to cucumber tags.
 *
 * @author Evgeniy Hraichonak
 * @date   09/03/2018
 */

public class Hooks {

    @Before
    public void maximizeBrowser() {
//        if (WebDriverRunner.hasWebDriverStarted()) {
//            WebDriverRunner.driver().getWebDriver().manage().window().maximize();
//        } else {
//            Configuration.startMaximized = true;
//        }
    }

    @io.cucumber.java.Before("@proxyDownload")
    public void proxyDownload() {
        Configuration.fileDownload = FileDownloadMode.PROXY;
        Configuration.proxyEnabled = true;
    }
    @After
    public void closeDriver() {
//        WebDriverRunner.driver().close();
    }

    @After
    public void onTestFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                File screenshot = Screenshots.takeScreenShotAsFile();
                InputStream targetStream = new FileInputStream(screenshot);
                Allure.addAttachment("Screenshot on fail", "image/png", targetStream, "png");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Boolean ignoreCleanup() {
        return PropertiesHelper.getBoolPropValue("ignoreCleanup");
    }

    @Before(value = "@PrepareRescueQuoteCustomer")
    public void prepareResqueQuoteCustomer() {
        if (!ignoreCleanup()) {
            String commonCompanyName = BaseSteps.commonCompanyName;
            List<HashMap> quotes = EntityRESTHelper.getEntities(BasicEntity.BasicEntityTypeEnum.QUOTE).stream().filter(it -> it.get("customer").toString().contains("name=" + commonCompanyName)).collect(Collectors.toList());
            for (HashMap quoteAttributes : quotes) {
                EntityRESTHelper.deleteEntity(new Quote().withId(quoteAttributes.get("id").toString()));
            }

            List<HashMap> entities = RescueQuotesRESTHelper.getRescueQuotesCustomers().extract().as(List.class);
            HashMap targetCustomer = entities.stream().filter(it -> it.toString().contains("name=" + commonCompanyName)).findFirst().orElse(null);
            if (targetCustomer == null) {
                CommonSteps.user_logged_in();
                CreateRescueCreateCustomerStepPage createRescueCustomerPage= CreateRescueCreateCustomerStepPage.open();
                createRescueCustomerPage.fillCustomerDetails(
                    commonCompanyName,
                    "Cisco",
                    "100000"+CommonSteps.currentForkIndex,
                    BaseSteps.commonCompanyName.replace(" ","_")+"_contact@mail.com",
                    "01/01/2025",
                    "01/01/2020",
                    "01/01/2025",
                    "AT Service " +     BaseSteps.currentForkIndex,
                     Arrays.asList(BaseSteps.commonCompanyName),
                     Arrays.asList("AT")
                );
                BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.NEXT"));
                BasicPage.getPage().waitForNotification(false, LocalizationHelper.getLocValue("QUOTE.ADD.CREATED"));
                String[] urlParts = WebDriverRunner.url().split("/");
                EntityRESTHelper.deleteEntity(new Quote().withId(urlParts[urlParts.length-2]));
            }
        }
    }
}
