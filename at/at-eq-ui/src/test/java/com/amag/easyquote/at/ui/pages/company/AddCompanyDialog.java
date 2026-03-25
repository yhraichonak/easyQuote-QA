package com.amag.easyquote.at.ui.pages.company;

import com.amag.easyquote.at.api.entities.Company;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Selenide;

public class AddCompanyDialog extends BaseDialog {
    CompanyInfoModule companyInfoModule;

    public AddCompanyDialog() {
        this.dialogElement = Selenide.$("app-company-add");
        companyInfoModule = new CompanyInfoModule(dialogElement);
    }

    public AddCompanyDialog fillCompanyDetails(Company company) {
        companyInfoModule.fillCompanyInfo(company);
        return this;
    }

    public void doClose() {
        clickButton(LocalizationHelper.getLocValue("COMMON.CLOSE"));
    }

    public void doSave() {
        clickButton(LocalizationHelper.getLocValue("COMMON.SAVE"));
    }

    public void doUpdate() {
        clickButton(LocalizationHelper.getLocValue("COMMON.UPDATE"));
    }
}