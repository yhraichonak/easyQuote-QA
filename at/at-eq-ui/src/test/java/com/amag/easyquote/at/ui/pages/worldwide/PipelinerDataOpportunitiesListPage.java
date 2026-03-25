package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class PipelinerDataOpportunitiesListPage extends BasicPage {
    static public PipelinerDataOpportunitiesListPage getPage() {
        return  getPage(PipelinerDataOpportunitiesListPage.class,false);
    }
    static String url="/worldwide/upload-opportunities";

    static public PipelinerDataOpportunitiesListPage open() {
        Selenide.open(url  );
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
        Selenide.$("app-upload-opportunities").shouldBe(Condition.visible);
    }

    public static class PipelinerDataPage extends BasicPage {
        static public PipelinerDataPage getPage() {
            return  getPage(PipelinerDataPage.class,false);
        }
        static String url="/worldwide/customers";

        static public PipelinerDataPage open() {
            Selenide.open(url  );
           waitForLoaded();
            return getPage();
        }

        public static  void waitForLoaded() {
            getButton(LocalizationHelper.getLocValue("OPP.CREATE_OPPORTUNITY_BUTTON")).shouldBe(Condition.visible);
        }

    }
}
