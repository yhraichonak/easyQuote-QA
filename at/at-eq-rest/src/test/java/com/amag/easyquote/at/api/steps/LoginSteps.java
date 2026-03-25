package com.amag.easyquote.at.api.steps;


import com.amag.easyquote.at.api.entities.User;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.GenericRESTHelper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;

import java.util.HashMap;

public class LoginSteps extends BaseSteps{
    @When("^User tries to login into system with username \"(.*)\" and password \"(.*)\"$")
    public void user_tries_to_login(String username, String password) {
        currentResponse.set(GenericRESTHelper.userTriesToLogin(processParameter(username), processParameter(password)));
    }
    @When("^User tries to login into system with default username and password \"(.*)\"$")
    public void default_user_tries_to_login(String password) {
        currentResponse.set(GenericRESTHelper.userTriesToLogin( PropertiesHelper.getPropValueWithPlaceholder(PropertiesHelper.DEFAULT_USER_TEMPLATE_PROP_NAME,currentForkIndex),
                processParameter(password)));
    }

    @Then("^Verify that user is logged (in|out)$")
    public void user_is_logged_into(String action) {
        currentResponse.get().statusCode(200);
    }

    @Given("^User is logged into system$")
    public void user_logged_in() {
        User curUser = new User(
                PropertiesHelper.getPropValueWithPlaceholder(PropertiesHelper.DEFAULT_USER_TEMPLATE_PROP_NAME,
                        currentForkIndex),
                PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME));
        ValidatableResponse resp = GenericRESTHelper.userTriesToLogin(curUser);
        curUser.authToken = (String)resp.extract().as(HashMap.class).get("access_token");
        currentUser.set(curUser);
    }
}
