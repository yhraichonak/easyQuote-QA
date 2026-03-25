package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Company;
import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.api.entities.User;
import com.amag.easyquote.at.api.entities.BasicEntity.BasicEntityTypeEnum;
import com.amag.easyquote.at.ui.modules.AuditDialog;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.*;
import com.amag.easyquote.at.ui.pages.asset.AssetAddPage;
import com.amag.easyquote.at.ui.pages.company.AddCompanyDialog;
import com.amag.easyquote.at.ui.pages.company.CompanyListPage;
import com.amag.easyquote.at.ui.pages.worldwide.OpportunitiesPipelinePage;
import com.amag.easyquote.at.ui.pages.worldwide.PipelinerDataOpportunitiesListPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.*;
import com.codeborne.selenide.*;
import com.codeborne.selenide.ex.ElementNotFound;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;

import io.restassured.response.ValidatableResponse;
import org.apache.maven.shared.utils.io.DirectoryScanner;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.Assert;
import org.openqa.selenium.By;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class CommonSteps extends BaseSteps {

    @Given("^UI: User is logged into system$")
    public static void user_logged_in() {
        User curUser = new User().withUsername(
                PropertiesHelper.getPropValueWithPlaceholder(PropertiesHelper.DEFAULT_USER_TEMPLATE_PROP_NAME,
                        currentForkIndex))
                .withPassword(PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME));
        ui_user_logged_in(curUser);
    }
    @Given("^UI: User \"(.*)\" is logged into system with password \"(.*)\" or \"(.*)\"$")
    public static void user_logged_in_with_passwords(String username, String password, String altPassword) {
        username=processParameter(username);
        password=processParameter(password);
        altPassword=processParameter(altPassword);
        ValidatableResponse response=GenericRESTHelper.userTriesToLogin(processParameter(username), processParameter(password));
        CommonSteps.currentPassword.set((response.extract().statusCode()==200)? password: altPassword);
        User curUser = new User().withUsername(username).withPassword(CommonSteps.currentPassword.get());
        ui_user_logged_in(curUser);
    }
    @Given("^UI: User opens (Asset Add|Pipeliner Data|Profile|WW Opportunities Pipeline) page$")
    public static BasicPage open_page(String pageName) {
        switch (pageName){
            case "Asset Add": return AssetAddPage.open();
            case "Pipeliner Data": return PipelinerDataOpportunitiesListPage.PipelinerDataPage.open();
            case "Profile": return ProfilePage.open();
            case "WW Opportunities Pipeline": return OpportunitiesPipelinePage.open();
            default: throw new AssertionError("Unsupported page for navigation provided");
        }
    }
    @When("^UI: The user syncs the (quote|opportunity|company) \"(.*)\" data$")
    public static void the_user_syncs_entity(String entityType, String name) {
        name=processParameter(name);
        String id=EntityRESTHelper.getEntityIdByText(BasicEntityTypeEnum.getEnum(entityType),name);
        EntityRESTHelper.userSyncsEntity(entityType, id);
    }


    @When("^UI: The user changes the (quote|opportunity|company) owner to \"(.*)\" user$")
    public static void the_user_changes_opp_owner(String item, String altUser) {
        altUser = processParameter(altUser);
        String userId= UsersRESTHelper.getUserByEmail(altUser).get("id").toString();
        if (item.contains("opportunity"))
            OpportunityRESTHelper.userTriesToChangeOpportunityOwner(getCurrentOpportunity().id,userId, BaseSteps.getDefaultUserToken());
        else if (item.contains("quote"))
            QuotesRESTHelper.userTriesToChangeQuoteOwner(getCurrentWWQuote().id,userId, BaseSteps.getDefaultUserToken());
        else if (item.contains("company"))
            CompanyRESTHelper.userTriesToChangeCompanyOwner(getCurrentCompany().id,userId, BaseSteps.getDefaultUserToken());
        else
            throw new RuntimeException("Unable to change ownership of "+item);
         }

    @When("^UI: The user changes the (company) \"(.*)\" owner to \"(.*)\" user$")
    public static void the_user_changes_object_owner(String item, String name, String altUser) {
        altUser = processParameter(altUser);

        String userId = UsersRESTHelper.getUserByEmail(altUser).get("id").toString();
        if (item.contains("company")) {
            name = processParameter(name);
            CompanyRESTHelper.userTriesToChangeCompanyOwner(
                    EntityRESTHelper.getEntityIdByText(BasicEntityTypeEnum.COMPANY, name),
                    userId,
                    BaseSteps.getDefaultUserToken());
            BaseSteps.addCurrentEntity(new Company(name));
        } else
            throw new RuntimeException("Unable to change ownership of " + item);
    }

    @When("^UI: The user resets the (quote|opportunity|company) owner from \"(.*)\" user$")
    public static void the_user_revert_opp_owner(String item,String altUser) {
        altUser = processParameter(altUser);
        if (item.contains("opportunity"))
            OpportunityRESTHelper.userTriesToChangeOpportunityOwner(getCurrentOpportunity().id,
                    UsersRESTHelper.getUserByEmail(defaultUser.get().email).get("id").toString(),
                    BaseSteps.getUserAuthToken(new User().withEmail(altUser).withPassword(
                            PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME))));
        else if (item.contains("quote"))
            QuotesRESTHelper.userTriesToChangeQuoteOwner(getCurrentWWQuote().id,
                    UsersRESTHelper.getUserByEmail(defaultUser.get().email).get("id").toString(),
                    BaseSteps.getUserAuthToken(new User().withEmail(altUser).withPassword(
                            PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME))));
        else if (item.contains("company"))
            CompanyRESTHelper.userTriesToChangeCompanyOwner(getCurrentCompany().id,
                    UsersRESTHelper.getUserByEmail(defaultUser.get().email).get("id").toString(),
                    BaseSteps.getUserAuthToken(new User().withEmail(altUser).withPassword(
                            PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME))));
    }
    @Step
    public static  void user_tries_to_logout() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            if (Selenide.$$("button[name='user']").filter(Condition.visible).size()>0){
                BasicPage.getPage().logout();
                Selenide.sleep(500);
                currentUser.set(null);
                BaseSteps.getDefaultUserToken(true);
            }
        }
    }
    @Step
    public static  void logout() {
                currentUser.set(null);
                BasicPage.getPage().logout();
                Selenide.sleep(500);
                BaseSteps.getDefaultUserToken(true);
    }
    @When("^UI: User clicks '(.*)' button$")
    public void clickButton(String buttonTitle) {
        BasicPage.getPage().clickButton(processParameter(buttonTitle));
    }

    @When("^UI: User waits until page is loaded$")
    public void waitForPageLoaded() {
        BasicPage.getPage().waitForPageLoaded();
    }

    @Then("^UI: Verify that button '(.*)' is (enabled|disabled)$")
    public void verifyButtonState(String buttonTitle, String state) {
        SelenideElement targetButton = Selenide.$(By.xpath(".//button[contains(.,'" + processParameter(buttonTitle) + "')]"));
        switch (state) {
            case "enabled":
                targetButton.shouldBe(Condition.enabled);
                break;
            case "disabled":
                targetButton.shouldBe(Condition.disabled);
                break;
            default: throw new RuntimeException("Non-supported state provided"+state);
        }
    }


    @Then("^UI: Verify that the dialog button '(.*)' is (enabled|disabled)$")
    public void verifyDialogButtonState(String buttonTitle, String state) {
        buttonTitle=processParameter(buttonTitle);
        SelenideElement targetButton = Selenide.$(By.xpath(".//modal-container//button[contains(.,'" + buttonTitle + "')]"));
        switch (state) {
            case "enabled":
                targetButton.shouldBe(Condition.enabled);
                break;
            case "disabled":
                targetButton.shouldBe(Condition.disabled);
                break;
            default: throw new RuntimeException("Non-supported state provided"+state);
        }
    }
    @When("^UI: User waits for (success|error) notification '(.*)'$")
    public static void waitForNotification(String isError, String notification) {
       BasicPage.getPage().waitForNotification(isError.equalsIgnoreCase("error"), processParameter(notification));
    }
    @When("^UI: User waits for (success|error) notification '(.*)' with (\\d*) seconds timeout$")
    public static void waitForNotification(String isError, String notification, int timeout) {
        BasicPage.getPage().waitForNotification(isError.equalsIgnoreCase("error"), processParameter(notification),timeout);
    }
    @When("^UI: User waits for (success|error) notification$")
    public static void waitForNotification(String isError) {
        BasicPage.getPage().waitForNotification(isError.equalsIgnoreCase("error"));
    }

    @When("^UI: User waits for error notification panel '(.*)'$")
    public static void waitForNotificationPanel(String message) {
        BasicPage.getPage().waitForNotificationPanel(CommonSteps.processParameter(message));
    }

    @When("^UI: User refreshes the page$")
    public static void refreshPage() {
        BasicPage.getPage().refresh();
        BasicPage.waitForSpinnerDisappears();
        }

    @When("^UI: User switches to the new tab$")
    public static void switchToNEwTab() {
        BasicPage.getPage().switchToNewTab();

    }

    @Then("^UI: User verifies that the (company|primary account|opportunity) \"(.*)\" details page opened")
    public void verifyItemsDetailsPage(String itemType, String itemName) {
        if (itemType.contains("company") || itemType.contains("account")) {
            MatcherAssert.assertThat(WebDriverRunner.getWebDriver().getCurrentUrl(), containsString("company/view"));
            Selenide.$("h2").shouldHave(Condition.matchText(".*" + processParameter(itemName) + ".*"));
        } else if (itemType.contains("opportunity")) {
            MatcherAssert.assertThat(WebDriverRunner.getWebDriver().getCurrentUrl(), containsString("view-opportunity"));
            BasicPage.getPage(OpportunityViewPage.class).getOpportunityInfo().shouldHave(Condition.value(processParameter(itemName)));
        } else {
            throw new RuntimeException("Not implemented yet verification for item of type " + itemType);
        }
    }

    @When("^UI: wait for spinner disappears$")
    public static void waitForSpinnerDisappears() {
        BasicPage.waitForSpinnerDisappears();
    }
    
    @When( "^UI: Wait for button spinner disappears$" )
    public static void waitForButtonSpinnerDisappears() {
      BasicPage.waitForButtonSpinnerDisappears();
    }


    @When("^UI: User verifies that (appointment|document|note|task|opportunity|asset group|asset|item) '(.*)' (appeared on|disappeared from|is present in|isn't present in) data table$")
    public static void verifyItemExistsInTable(String itemType, String appearDisappear, String targetText) {
       Map foundItem=null;
       try{
           foundItem=BasicPage.getPage().getDataTable().getRowCellMapWithText(targetText);
       }catch (ElementNotFound ex){
       }
       if (appearDisappear.startsWith("appeared on")||appearDisappear.startsWith("is present in")) {
           Assert.assertNotNull("Target " + itemType + " item [" + targetText + "] was not found in data table", foundItem);
       }else{
           Assert.assertNull("Unexpected " + itemType + " item [" + targetText + "] was found in data table", foundItem);
       }
    }


    @When("^UI: User fills data table cells$")
    public void fillTable(String columnValues) {
        BasicPage page = BasicPage.getPage(BasicPage.class);
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(columnValues));
        Selenide.sleep(1000);
        for (HashMap.Entry<String, String> entry : parameterMap.entrySet()) {
            BasicPage.getPage(BasicPage.class).getDataTable().getTableColumnCells(entry.getKey())
                    .stream().forEach(it -> BasicPage.fillElement(it.find("input[type='text']"), entry.getValue()));
        }

    }

    @When("^UI: User (selects|unselects) all items from data table$")
    public static void select_all_items(String isSelects) {
        BasicPage.getPage().getDataTable().setSelectAll(isSelects.equalsIgnoreCase("selects"));
    }

    @When("^UI: User clicks button '(.*)' for the item '(.*)' from data table$")
    public static void clickTableButton(String button, String rowText) {
        BasicPage.getPage().getDataTable().clickRowButton(rowText, button);
    }


    @When("^UI: Verify that (.+) table contains validation error \"(.*)\"$")
    public void verifyValidationMessage(String tableTitle,String validationError) {
        TableModule targetTable= new TableModule(
                Selenide.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, tableTitle))));
        targetTable.tableElement.find(".badge.badge-danger").shouldHave(Condition.text(processParameter(validationError)));
    }

    @When("^UI: Verify that \"(.*)\" dialog contains validation error \"(.*)\"$")
    public void verifyValidationMessageonDialog(String dialogName,String validationError) {
        new BaseDialog(processParameter(dialogName)).dialogElement.find(".badge.badge-danger").shouldHave(Condition.text(processParameter(validationError)));
    }

    @When("^UI: Verify that page (doesn't contain|contains) validation error \"(.*)\"$")
    public void verifyValidationMessagePresenseOnPage(String isContain, String validationError) {
        if (isContain.contains("contains")){
            MatcherAssert.assertThat(Selenide.$$(".badge.badge-danger").texts().toString(), Matchers.containsString(processParameter(validationError)));}
        else{
            MatcherAssert.assertThat(Selenide.$$(".badge.badge-danger").texts().toString(), Matchers.not(Matchers.containsString(processParameter(validationError))));
        }
    }

    @When("^UI: User verifies that (appointment|note|document|task|opportunity|asset|asset group|quote|item) '(.*)' appeared on data table with attributes$")
    @And("^UI: User verifies that (appointment|note|document|task|opportunity|asset|asset group|quote|item) '(.*)' appeared on data table with attributes '(.*)'$")
    @Then("^UI: User verifies that (appointment|note|document|task|opportunity|asset|asset group|quote|item) '(.*)' exists on data table with attributes$")
    public void verifyItemExistsInTableWithAttributes(String itemType, String targetText, String attributesMap) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(attributesMap));
        Map<String, SelenideElement> foundItem =  BasicPage.getPage().getDataTable().getRowCellMapWithText(processParameter(targetText));
        for (String key : parameterMap.keySet()) {
            String targetValue=parameterMap.get(key).toString();
            if (key.contains("contains:")){
                String clearKey=key.replace("contains:","");
                key=foundItem.keySet().stream().filter(it->it.contains(clearKey)).findFirst().orElse(null);
            }
            if (foundItem.get(key) == null) throw new AssertionError("Unable to find column [" + key + "]");
            Boolean regexp=false;
            if (targetValue.contains("matches:")){
                targetValue=targetValue.replace("matches:","");
                regexp=true;
            }
            if (foundItem.get(key).getText().isEmpty() || targetValue.startsWith("Input:")) {
                targetValue= targetValue.replace("Input:", "");
                SelenideElement controlElement=foundItem.get(key).find("input[type='text'],select");
                if (regexp) controlElement.shouldHave(Condition.attributeMatching("value",targetValue));
                else controlElement.shouldHave(Condition.value(targetValue));
            } else {
                if (regexp) foundItem.get(key).shouldHave(Condition.matchText(targetValue));
                else foundItem.get(key).shouldHave(Condition.text(targetValue));
            }
        }
    }
    @When("^UI: The user navigate to \"(.*)\" tab of the quote$")
    public static void openQuoteTab(String tab) {
        CreateWWQuoteCommonPage page=BasicPage.getPage(CreateWWQuoteCommonPage.class);
        page.openTopTab(tab);
        Selenide.sleep(500);
        page.waitForPageLoaded();

    }
    @When("^UI: User verifies that data table is empty$")
       public void verifyEmptyDataTable() {
        MatcherAssert.assertThat((BasicPage.getPage().getDataTable().rowsMap).size(), lessThan(2));
    }
    @When("^UI: User searches for (appointment|note|document|task|opportunity|asset|asset group|quote|margin|discount|items) by query '(.*)'$")
      public void searchForDataInTable(String itemType, String searchQuery) {
       BasicPage pge=BasicPage.getPage();
       BasicPage.getDataTableSearch().val(searchQuery);
       waitForTimeout(1);
    }
    @When("^UI: User verifies that (opportunity|asset|asset group) '(.*)' in column '(.*)' has options for selection$")
    public void verifyItemExistsInTableWithAttributes(String itemType, String targetText, String targetColumn, String targetValues) {
        SelenideElement targetControl = BasicPage.getPage().getDataTable().getRowCellMapWithText(targetText).get(targetColumn);
        ElementsCollection collection= targetControl.find("select").getSelectedOptions();
        targetControl.findAll("select option").should(CollectionCondition.textsInAnyOrder(targetValues.split("\n")));
    }
    @When("^UI: User opens opportunity '(.*)' update page$")
    public void openOpportunityUpdatePage(String opportunityText) {
        BasicPage.getPage().getDataTable().getTableRowRadio(opportunityText).click();
        BasicPage.getPage().getDataTable().clickRowButton(opportunityText, "Modify Opportunity");
    }

    @When("^UI: User opens the opportunity update page$")
    public void openTheOpportunityUpdatePage() {
        Opportunity opportunity= getCurrentOpportunity();
        BasicPage.getPage().getDataTable().clickRowMenu(opportunity.opportunityName,LocalizationHelper.getLocValue("OPP.BTN_MODIFY"));
        String [] urlParts=WebDriverRunner.url().replace("/list","").split("/");
        addCurrentEntity(opportunity.withId(urlParts[urlParts.length-1]));
    }
    @When("^The company has been configured(| ignoring existing)$")
    public static void tryToCreateCompany(String mode, String entityAtttributesMap) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(entityAtttributesMap));
        BasicEntity targetEntity = new Company(parameterMap);
        List<HashMap> existingItems = EntityRESTHelper.getEntitiesByText(BasicEntity.BasicEntityTypeEnum.COMPANY, targetEntity.getSearchField());
        if (existingItems.isEmpty() || (!existingItems.isEmpty() && !mode.contains("ignoring"))) {
            CompanyListPage.open();
            BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
            new AddCompanyDialog().fillCompanyDetails((Company)targetEntity).doSave();
            CommonSteps.waitForNotification("success");
            Selenide.sleep(1000);
            existingItems = EntityRESTHelper.getEntitiesByText(BasicEntity.BasicEntityTypeEnum.COMPANY, targetEntity.getSearchField());
        }
            HashMap existingItemAttributes = existingItems.get(0);
            addCurrentEntity(targetEntity.withId(existingItemAttributes.get("id").toString()));

    }

    @When("^UI: User verify that the (opportunity) field '(.*)' has (value|text) '(.*)'$")
    public void verifyTheOpportunityAttribute(String objectType,String attribute, String elementAttribute,String expectedValue) {
        attribute=processParameter(attribute);
        expectedValue=processParameter(expectedValue);
        if (objectType.equalsIgnoreCase("opportunity")) {
           OpportunityUpdatePage opportunityUpdatePage= BasicPage.getPage(OpportunityUpdatePage.class);
           switch (attribute)
           {
               case "Primary Account Name":
                   opportunityUpdatePage.getPrimaryAccount().should(Condition.matchText(processParameter(expectedValue)));
                   break;
               case "Primary Account Contact":
                   opportunityUpdatePage.getPrimaryAccountContact().should(Condition.matchText(processParameter(expectedValue)));
                   break;
               default:
                   SelenideElement valueElement=opportunityUpdatePage.getLabeledInput(attribute).getValueElement();
                   if (elementAttribute.equalsIgnoreCase("value")){
                       valueElement.shouldHave(Condition.value(expectedValue));
                   }else if (elementAttribute.equalsIgnoreCase("text")){
                       valueElement.shouldHave(Condition.text(expectedValue));
                   }
                   break;
           }
        }
    }

    @When("^UI: User verifies that the opportunity field 'Primary Account Name' has errors '(.*)'$")
    public void verifyTheOpportunityAccountErrors(String errorMessages) {
        ElementsCollection errors = BasicPage.getPage(OpportunityUpdatePage.class).getPrimaryAccountErrors();
        errors.shouldHave(CollectionCondition.textsInAnyOrder(errorMessages.split(",")));
    }
    @When("^UI: User verifies that the opportunity field '(Primary Account Name|Primary Account Contact)' has no errors$")
    public void verifyTheOpportunityAccountNoErrors(String fieldName) {
        ElementsCollection errors ;
        if (fieldName.equalsIgnoreCase("Primary Account Name")) {
            errors= BasicPage.getPage(OpportunityUpdatePage.class).getPrimaryAccountErrors();
        }else if (fieldName.equalsIgnoreCase("Primary Account Contact")) {
            errors= BasicPage.getPage(OpportunityUpdatePage.class).getPrimaryAccountContactErrors();
        }else{
            throw new RuntimeException("Unknown field block specified "+fieldName);
        }
        errors.shouldBe(CollectionCondition.empty);
    }

    @When("^UI: User verifies page form blue labeled values$")
    public void verifyPageFormBlueLabeledItems(String labeledValuesString) {
        BasicPage page=BasicPage.getPage();
        HashMap<String, String> labeledValues = JSONHelper.parseJsonStringToMap(processParameter(labeledValuesString));
        for (Map.Entry<String,String> entry: labeledValues.entrySet()){
            if (entry.getValue().startsWith("matches:"))
            {
                page.getBlueCol(entry.getKey()).should(Condition.matchText(entry.getValue().replace("matches:","")));
            }
            else  {
                page.getBlueCol(entry.getKey()).shouldHave(Condition.text(entry.getValue()));
            }
        }
    }
    @When("^UI: User verifies page form labeled values$")
    public void verifyPageFormLabeledItems(String labeledValuesString) {
        BasicPage page=BasicPage.getPage();
        HashMap<String, String> labeledValues = JSONHelper.parseJsonStringToMap(processParameter(labeledValuesString));
        for (Map.Entry<String,String> entry: labeledValues.entrySet()){
            if (entry.getValue().startsWith("matches:"))
            {
                page.getBoldCol(entry.getKey()).should(Condition.matchText(entry.getValue().replace("matches:","")));
            }
            else  {
                page.getBoldCol(entry.getKey()).shouldHave(Condition.text(entry.getValue()));
            }
        }
    }


    @Then("^user waits for file matching \"(.*)\" appear in Downloads for (\\d*) seconds")
    public static String waitForFileInDownloads(String targetFilename, int secondsToWait) {
        String downloadsDir = new File(".").getAbsolutePath()+"/build/downloads/";

        for (int i = 0; i < secondsToWait; i++) {
            try {
                System.out.println("DOWNLOADS DIR CONTENT:");
                try (Stream<Path> paths = Files.walk(Paths.get(downloadsDir))) {
                    paths.filter(Files::isRegularFile).forEach(System.out::println);
                }
            } catch (Throwable t) {
            }
            DirectoryScanner scanner = new DirectoryScanner();
            scanner.setIncludes("**/" + targetFilename);
            scanner.setBasedir(downloadsDir);
            scanner.setCaseSensitive(false);
            scanner.scan();
            String[] files = scanner.getIncludedFiles();
            if (files.length > 0) {
                String exportedFilePath = new File(downloadsDir + "/" + files[0]).getAbsolutePath();
                return exportedFilePath;
            }
            Selenide.sleep(1000);
        }
        throw new AssertionError("No new files matching " + targetFilename + " appeared in " + downloadsDir);
    }
    @Step
    public static void ui_user_logged_in(User curUser) {

        if ((currentUser.get() != null) && (!currentUser.get().username.equalsIgnoreCase(curUser.username))) {
            logout();
        }
        if (currentUser.get() == null) {
            LoginSteps.user_tries_to_login(curUser.username, curUser.password);
            LoginSteps.user_is_logged_into("in");
            waitForTimeout(2);
            currentUser.set(curUser);
        }
        if (WebDriverRunner.getWebDriver().getPageSource().contains("The page you are looking for was not found.")){
            DashboardPage.open();
        }
        set_language(PropertiesHelper.getPropValue("language"));
    }

    @Step
    public static void set_language(String  language) {
        SelenideElement languageMenu= Selenide.$$("button>img.flag-icon").stream().filter(it->it.getAttribute("src").contains("/lang/")).findFirst().get();
       if (!languageMenu.getAttribute("src").contains(language)) {
           languageMenu.click();
           SelenideElement menuItem=Selenide.$$("app-eq-header div.list-group.active .flag-icon").stream()
                   .filter(it -> it.getAttribute("src").contains(language)).findFirst().orElse(null);
           if (menuItem==null) throw new AssertionError("Unknown language specified ["+language+"]. Supported values [en,de,fr]");
           menuItem.click();
       }
    }
    
    @When( "^UI: User (activates|deactivates) item with '(.*)'$" )
    public void activateDeactivateItem( String p_action, String p_searchValue ) {
      if( p_action.equals( "activates" ) ) {
        BasicPage.getDataTable().clickRowMenu( processParameter( p_searchValue ), LocalizationHelper.getLocValue("COMMON.ACTIVATE") );
      } else {
        BasicPage.getDataTable().clickRowMenu( processParameter( p_searchValue ), LocalizationHelper.getLocValue("COMMON.DEACTIVATE") );
      }
      Selenide.sleep(1000);
    }
    
    @Then( "^UI: Verify the (margin|snd|promotion|prepay|multiyear|vendor|country) is(| not) active$" )
    public void verifyActiveItem( String p_entityType, String p_condition ) {
      BasicEntityTypeEnum l_entityType = BasicEntityTypeEnum.getEnum( p_entityType );
      
      if( p_condition.contains( "not" ) ) {
        assertNull( EntityRESTHelper.userGetsEntityDetails( l_entityType, getCurrentEntity( l_entityType ).id ).get( "activated_at" ) );
      } else {
        assertNotNull( EntityRESTHelper.userGetsEntityDetails( l_entityType, getCurrentEntity( l_entityType ).id ).get( "activated_at" ) );
      }
    }
    
    @When( "^UI: User opens the last page of the table$")
    public void goToLastPage() {
      BasicPage.getDataTable().goToLastPage();
      waitForSpinnerDisappears();
    }
    
    @When( "^UI: Show '(.*)' records in table$")
    public void showAllRecordsInTable( String p_numberOfRecords) {
      BasicPage.getDataTable().setRowsPerPage( Integer.parseInt( p_numberOfRecords ) );
      waitForSpinnerDisappears();
    }
    
    @Then( "UI: Verify the table contains only rows with '(.*)'$" )
    public void countRowsInTheTable( String p_expectedValue ) {
      BasicPage.getDataTable().asMap().entrySet()
        .stream()
        .forEach( i -> assertTrue(
            buildExceptionMessage( processParameter( p_expectedValue ), i.getKey().text() ), 
            i.getKey().is( Condition.text( processParameter( p_expectedValue ) ) ) 
        ) );
    }
    
    @When("^UI: User types '(.*)' in the search bar$")
    public void searchInTableSlowly( String p_searchQuery ) {
      SelenideElement l_searchBar = BasicPage.getDataTableSearch();
      l_searchBar.val( "" );
      for( String i : p_searchQuery.split( "" ) ) {
        l_searchBar.append( i );
        waitForSpinnerDisappears();
      }
      Selenide.sleep( 1000 );
    }
    
    @Then( "^UI: Verify that the field '(.*)' is(| not) empty$" )
        public void verifyEmpty( String p_fieldName, String p_condition ) {
      SelenideElement l_field = $( By.xpath( "//label[contains(@class,'control-label') and contains(.,\"" +processParameter( p_fieldName) + "\")]/following-sibling::*" ) );

      if( p_condition.contains( "not" ) ) {
        l_field.shouldNotBe( Condition.empty );
      } else {
        l_field.shouldBe( Condition.empty );
      }
    }
    
    @When( "^UI: User sorts table by the column '(.*)'$" )
    public void sortTableByColumn( String p_columnName ) {
        p_columnName=processParameter(p_columnName);
      $( By.xpath( "//*[@class='fa fa-sort']/parent::*[contains(.,'" + p_columnName +"')]" ) ).click();
      BasicPage.waitForSpinnerDisappears();
    }
    
    @Then( "^UI: Verify that the table is sorted by '(.*)' in (ascending|descending) order$" )
    public void verifySorted( String p_columnName, String p_sortOrder ) {
        p_columnName=processParameter(p_columnName);
      List<SelenideElement> l_columnElements = BasicPage.getDataTable().getColumnCellsInPresentOrder( p_columnName );
      try {
        verifyColumnOrder( l_columnElements, getColumnType( l_columnElements ), p_sortOrder );
      } catch( AssertionError e_assertionError ) {
        throw new AssertionError( "Column '" + p_columnName + "' isn't sorted in " + p_sortOrder + " order as expected", e_assertionError );
      }  
    }
    
    @Then( "^UI: Verify that files '(.*)' and '(.*)' are (equal|different)$" )
    public void compareFileBytes( String p_file1, String p_file2, String p_option ) {
      if( p_option.equals( "equal" ) ) {
        assertTrue( "The files " + p_file1 + " and " + p_file2 + " aren't equal", Arrays.equals( getSavedFileBytes( p_file1 ), getSavedFileBytes( p_file2 ) ) );
      } else {
        assertFalse( "The files " + p_file1 + " and " + p_file2 + " aren't different", Arrays.equals( getSavedFileBytes( p_file1 ), getSavedFileBytes( p_file2 ) ) );
      }
    }

    //TODO: merge steps below for task.note/attachment with other common steps above

    @When("^UI: User deletes (|document|appointment|task|note|attachment|item) '(.*)'$")
    public void deleteEntity(String entityType,String entityName) {
        BasicPage.getDataTable().clickRowMenu(entityName, LocalizationHelper.getLocValue("COMMON.DELETE"));
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.YES"));
    }

    @When("^UI: User views audit for (document|appointment|task|note|attachment) '(.*)'$")
    public void viewEntityAudit(String entityType,String entityName) {
        CreateWWQuoteCommonPage page= BasicPage.getPage(CreateWWQuoteCommonPage.class);
        BasicPage.getDataTable().clickRowMenu(entityName, LocalizationHelper.getLocValue("COMMON.AUDIT"));
    }
    @When("^UI: User verifies audit dialog contains item '(.*)'$")
    public void verifyAuditDialog(String auditEntry) {
        AuditDialog ad=new AuditDialog();
        MatcherAssert.assertThat(ad.getLogsTableElement().getText(), Matchers.matchesPattern(auditEntry));
    }
    @When("^UI: User views (document|appointment|task|note|attachment) '(.*)'$")
    public void viewEntity(String entityType,String entityName) {
        CreateWWQuoteCommonPage page= BasicPage.getPage(CreateWWQuoteCommonPage.class);
        BasicPage.getDataTable().clickRowMenu(entityName, "View");
    }

    @When("^UI: User verifies audit table contains item '(.*)'$")
    public void verifyAuditTable(String auditEntry) {
        Selenide.$("app-entity-log").shouldHave(Condition.matchText(auditEntry));
    }

    @When("^UI: User verifies that audit data table is empty$")
    public void verifyEmptyAuditDataTable() {
        MatcherAssert.assertThat(Selenide.$$("table.log-table>tbody").last().text().trim(),equalTo("") );
    }

    @When("^UI: Verify user can export audit data as (PDF|CSV)$")
    public void exportAuditData(String button) {
        BasicPage.getPage().clickButton(button);
        CommonSteps.addCurrentDownloads(new File(CommonSteps.waitForFileInDownloads("detail."+button.toLowerCase(),10)));
    }
    
    
    private String buildExceptionMessage( String p_expectedValue, String p_tableRow ) {
      //check search scenario in assets.feature for clarification
      if( p_expectedValue.equals( "[DEV]" ) ) {
        return "Asset with customer containing '[DEV]' must be present in the table, otherwise the search test in asset.feature will fail";
      } else if( p_expectedValue.equals( "EPD" ) ) {
        return "Asset with RFQ containing 'EPD' must be present in the table, otherwise the search test in asset.feature will fail";
      }
      return "Table row '" + p_tableRow + "' does not contain '" + p_expectedValue + "'";
     }
    
    private void compareCellsAsDate( SelenideElement p_cellInCurrentRow, SelenideElement p_cellInNextRow, String p_sortOrder ) {
      DateTimeFormatter l_formatter = DateTimeFormatter.ofPattern( "MM/dd/yyyy" );
      
      if( p_sortOrder.equals( "ascending" ) ) {
        assertTrue( LocalDate.parse( p_cellInCurrentRow.text(), l_formatter ).compareTo( LocalDate.parse( p_cellInNextRow.text(), l_formatter ) ) <= 0 );
      } else {
        assertTrue( LocalDate.parse( p_cellInCurrentRow.text(), l_formatter ).compareTo( LocalDate.parse( p_cellInNextRow.text(), l_formatter ) ) >= 0 );
      }
    }

    private void compareCellsAsText( SelenideElement p_cellInCurrentRow, SelenideElement p_cellInNextRow, String p_sortOrder ) {
      String l_currentCell = p_cellInCurrentRow.text().replaceAll("\u00C5","a").toLowerCase();
      String l_nextCell = p_cellInNextRow.text().replaceAll("\u00C5","a").toLowerCase();

      if( p_sortOrder.equals( "ascending" ) ) {
        assertTrue( l_currentCell.compareTo( l_nextCell ) <= 0 );
      } else {
        assertTrue( l_currentCell.compareTo( l_nextCell ) >= 0 );
      }
    }
    
    private void compareCellsAsNumber( SelenideElement p_cellInCurrentRow, SelenideElement p_cellInNextRow, String p_sortOrder ) {
      if( p_sortOrder.equals( "ascending" ) ) {
        assertTrue( Double.parseDouble( p_cellInCurrentRow.text().replace( "%", "" ) ) <= Double.parseDouble( p_cellInNextRow.text().replace( "%", "" ) ) );
      } else {
        assertTrue( Double.parseDouble( p_cellInCurrentRow.text().replace( "%", "" ) ) >= Double.parseDouble( p_cellInNextRow.text().replace( "%", "" ) ) );
      }
    }
    
    private boolean isDate( SelenideElement p_cellInCurrentRow ) {
      try {
        LocalDate.parse( p_cellInCurrentRow.text(), DateTimeFormatter.ofPattern( "MM/dd/yyyy" ) );
      } catch( DateTimeParseException e_parseException ) {
        return false;
      }
      return true;
    }
    
    private boolean isNumber( SelenideElement l_cellInCurrentRow ) {
      try {
        Double.parseDouble( l_cellInCurrentRow.text().replace( "%", "" ) );
      } catch( NumberFormatException e_parseException ) {
        return false;
      }
      return true;
    }
    
    private String getColumnType( List<SelenideElement> p_column ) {
      if( isDate( p_column.get( 0 ) ) && isDate( p_column.get( p_column.size() - 1 ) ) ) {
        return "date";
      } else if( isNumber( p_column.get( 0 ) ) && isNumber( p_column.get( p_column.size() - 1 ) ) ) {
        return "number";
      } else {
        return "text";
      }
    }
    
    private void verifyColumnOrder( List<SelenideElement> l_columnElements, String l_columnType, String p_sortOrder ) {
      for( int i = 0; i < l_columnElements.size() - 1; i++ ) {
        switch( l_columnType ) {
          case "date":
            compareCellsAsDate( l_columnElements.get( i ), l_columnElements.get( i + 1 ), p_sortOrder );
            break;
          case "number":
            compareCellsAsNumber( l_columnElements.get( i ), l_columnElements.get( i + 1 ), p_sortOrder );
            break;
          default:
            compareCellsAsText( l_columnElements.get( i ), l_columnElements.get( i + 1 ), p_sortOrder );
        } 
      }
    }
    
}
