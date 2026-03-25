package com.amag.easyquote.at.api.runners.parallel;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.Rule;
import org.junit.contrib.java.lang.system.ExpectedSystemExit;
import org.junit.contrib.java.lang.system.SystemErrRule;
import org.junit.contrib.java.lang.system.SystemOutRule;
import org.junit.rules.RuleChain;
import org.junit.rules.TestRule;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features={ "src/test/resources/features/api/",},
        glue="com.amag.easyquote.api",
        plugin={"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" }
)
public class APIParallelTestsRunner6 {
    private final ExpectedSystemExit exit = ExpectedSystemExit.none();
    private final SystemErrRule err = new SystemErrRule().enableLog().muteForSuccessfulTests();
    private final SystemOutRule out = new SystemOutRule().enableLog().muteForSuccessfulTests();

    @Rule
    public final TestRule rule = RuleChain.outerRule(exit).around(err).around(out);
}
