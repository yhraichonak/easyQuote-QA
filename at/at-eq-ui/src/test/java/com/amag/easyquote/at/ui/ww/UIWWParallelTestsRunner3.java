package com.amag.easyquote.at.ui.ww;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.contrib.java.lang.system.ExpectedSystemExit;
import org.junit.contrib.java.lang.system.SystemErrRule;
import org.junit.contrib.java.lang.system.SystemOutRule;
import org.junit.rules.RuleChain;
import org.junit.rules.TestRule;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features=
                {
                        "src/test/resources/features/ui/worldwide/quotes/create_quote_discounts.feature" +
                        "src/test/resources/features/ui/worldwide/quotes/create_quote_margin_tax.feature" +
                        "src/test/resources/features/ui/worldwide/quotes/contract/create_contract_quote_mapping_review.feature"+
                        "src/test/resources/features/ui/worldwide/quotes/create_quote_preview.feature"+
                        "src/test/resources/features/ui/worldwide/quotes/contract/create_contract_quote_mapping_review_multi_suppliers.feature"+
                        "src/test/resources/features/ui/worldwide/quotes/create_quote_preview_groups.feature"+
                        "src/test/resources/features/ui/worldwide/quotes/create_quote_tasks.feature"+
                        "src/test/resources/features/ui/worldwide/upload_data.feature"
                },
        glue={"com.amag.easyquote"},
        plugin={"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class UIWWParallelTestsRunner3
{
    private final ExpectedSystemExit exit = ExpectedSystemExit.none();
    private final SystemErrRule err = new SystemErrRule().enableLog().muteForSuccessfulTests();
    private final SystemOutRule out = new SystemOutRule().enableLog().muteForSuccessfulTests();
    @Rule
    public final TestRule rule = RuleChain.outerRule(exit).around(err).around(out);
    @BeforeClass
    public static void setUpClass() throws Exception
    {

        System.setProperty("java.util.logging.SimpleFormatter.format", "%1$tT %4$s %5$s%6$s%n");
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }
}
