package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.utils.PropertiesHelper;
import com.codeborne.selenide.*;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

/*
 * Login specific Cucumber steps
 *
 * @author Evgeniy Hraichonak
 * @date   09/03/2018
 */
public class LoginSteps extends BaseSteps {

    @When("^UI: User tries to login into system with username \"(.*)\" and password \"(.*)\"$")
    public static void user_tries_to_login(String username, String password) {
        CommonSteps.user_tries_to_logout();
        LoginPage loginPae= new  LoginPage().open();
        loginPae.tryLoginAs(processParameter(username),processParameter(password));
    }
    @When("^UI: User tries to login into system with default username and password \"(.*)\"$")
    public static void defaut_user_tries_to_login(String password) {
        CommonSteps.user_tries_to_logout();
        LoginPage loginPae= new  LoginPage().open();
        loginPae.tryLoginAs(PropertiesHelper.getPropValueWithPlaceholder(PropertiesHelper.DEFAULT_USER_TEMPLATE_PROP_NAME,currentForkIndex),
                processParameter(password));
    }


    @When("^UI: The user tries to log out$")
    public static void the_user_tries_to_logout() {
        BasicPage.getPage().logout();
        currentUser.set(null);
    }

    @Then("^UI: Verify that user is logged (in|out)$")
    public static void user_is_logged_into(String action) {
        if (action.equalsIgnoreCase("in")){
           BasicPage.getPage().waitForPageLoaded();
        }else{
            new LoginPage().waitForPageLoaded();
            currentUser.set(null);
        }
    }

    @Then("^UI: Verify that user cannot login into system due to error \"(.*)\"$")
    public static void user_cannot_login_with_error(String error) {
        LoginPage.getPage().errorMessages().shouldHave(CollectionCondition.texts(error));
    }
    @Then("^UI: Verify that login error \"(.*)\" appeared$")
    public static void verify_login_error_appears(String errorMessage) {
    $(".MuiSnackbar-root").shouldBe(Condition.visible).shouldHave(Condition.text(errorMessage));
    }
}
