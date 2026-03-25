package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.api.entities.Attachment;
import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.ui.modules.sidebar.AttachmentsModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import io.cucumber.java.en.When;

import java.io.File;

public class DocumentSteps extends BaseSteps {

    @When("^UI: The user creates document '(.*)' from file '(.*)'")
    public static void the_user_creates_attachment(String attachmentName, String filename) {
        Attachment attachment = new Attachment().withName(attachmentName).withFile(filename);
        BasicPage.getPage(CreateWWQuoteCommonPage.class).openTopTab(LocalizationHelper.getLocValue("OPP.TAB.DOCUMENTS"));
        new AttachmentsModule().addAttachment(attachment);
        BasicPage.waitForSpinnerDisappears();
        addCurrentEntity(attachment);
    }
    @When("^UI: The user downloads document \"(.*)\"")
    public static void the_user_download_attachment(String attachmentName) {
        BasicPage.getDataTable().clickRowMenu(attachmentName,LocalizationHelper.getLocValue("COMMON.DOWNLOAD"));
        CommonSteps.addCurrentDownloads(new File(CommonSteps.waitForFileInDownloads(
                ((Attachment)CommonSteps.getCurrentEntity((BasicEntity.BasicEntityTypeEnum.ATTACHMENT))).getFileName(),10)));
    }

}
