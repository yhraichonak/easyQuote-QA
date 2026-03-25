package com.amag.easyquote.at.api;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.api.steps.BaseSteps;
import com.amag.easyquote.at.api.steps.GenericSteps;
import com.amag.easyquote.at.api.steps.QuotesSteps;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Hooks {
    static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void clearCommonObjects() {
        BaseSteps.currentUsers.set(new ArrayList<>());
        BaseSteps.currentAssets.set(new ArrayList<>());
        BaseSteps.currentWWQuotes.set(new ArrayList<>());
        BaseSteps.currentQuotes.set(new ArrayList<>());
        BaseSteps.currentOpportunities.set(new ArrayList<>());
        BaseSteps.currentCompanies.set(new ArrayList<>());
        BaseSteps.currentAddresses.set(new ArrayList<>());
        BaseSteps.currentContacts.set(new ArrayList<>());
    }
    @After
    public void tearDown(Scenario scenario) {
        BaseSteps.currentPassword.set(null);
        logger.info("Test scenario: '"+scenario.getName()+"' ["+scenario.getId().toString()+"] has finished ["+scenario.getStatus()+"]");
    }

    public Boolean ignoreCleanup() {
        return PropertiesHelper.getBoolPropValue("ignoreCleanup");
    }


    @After(value = "@LostTestOpportunity")
    public void lostTestOpportunity() {
        if (!ignoreCleanup()) {
            List<Opportunity> opportunities= BaseSteps.currentOpportunities.get();
            if (opportunities.size() > 0) {
                for (Opportunity opportunity : opportunities) {
                    OpportunityRESTHelper.lostOpportunity(opportunity);
                }
            }
        }
    }
    @Before
    public void prepareCompany() {
      List<HashMap> matchingEntries= EntityRESTHelper.getEntitiesByText(BasicEntity.BasicEntityTypeEnum.COMPANY, BaseSteps.commonCompanyName);
        if (matchingEntries.isEmpty()){
            GenericSteps.tryToCreateEntity(
                    "address", "ignoring existing",
                    "{  \"type\":\"Invoice\", \"is_default\":\"true\", \"address1\":\""+BaseSteps.commonCompanyName+" invoice address\", \"address2\":\"Address\",\n" +
                      " \"city\":\"Bethesda\", \"state\":\"Wisconsin\",\"zip\":\"MD 20814\", \"country\":\"United Kingdom\" }");
            GenericSteps.tryToCreateEntity(
                    "address", "ignoring existing",
                    "{   \"type\":\"Hardware\", \"is_default\":\"true\", \"address1\":\""+BaseSteps.commonCompanyName+" hardware address\", \"address2\":\"Address\",\n" +
                     "   \"city\":\"Bethesda\", \"state\":\"Wisconsin\", \"zip\":\"MD 20814\", \"country\":\"United Kingdom\" }");
            GenericSteps.tryToCreateEntity(
                    "contact", "ignoring existing",
                 "  {  \"contactType\":\"Hardware\", \"default\":\"true\", \"verified\":\"true\", \"firstName\":\"AT\",\n" +
                         "       \"lastName\":\"Lastname\", \"email\": \""+BaseSteps.commonCompanyName.replace(" ","_")+"_contact@mail.com\"}");
            GenericSteps.tryToCreateEntity(
                    "contact", "ignoring existing",
                    "  {  \"contactType\":\"Invoice\", \"default\":\"true\", \"verified\":\"true\", \"firstName\":\"AT\",\n" +
                            "       \"lastName\":\"Lastname\", \"email\": \""+BaseSteps.commonCompanyName.replace(" ","_")+"_contact_invoice@mail.com\"}");

            GenericSteps.tryToCreateEntity(
                    "company", "ignoring existing",
                    " {   \"type\":\"External\", \"name\":\""+BaseSteps.commonCompanyName+"\", \"category\":\"End User\", \"vat\":\"[UNIQUE]\", \"vat_type\":\"VAT Number\",\n" +
                            " \"email\": \"hardware@mail.ru\", \"source\": \"S4\", \"vendor\": \"Cisco\",\n" +
                            " \"addresses\": \""+BaseSteps.commonCompanyName+" invoice address,"+BaseSteps.commonCompanyName+" hardware address\", \"contacts\": \""+BaseSteps.commonCompanyName.replace(" ","_")+"_contact@mail.com,"+BaseSteps.commonCompanyName.replace(" ","_")+"_contact_invoice@mail.com\" }");
        }
    }

    @After(value = "@ClearTestOpportunity")
    public void clearTestOpportunity() {
        if (!ignoreCleanup()) {
            List<Opportunity> opportunities= BaseSteps.currentOpportunities.get();
            if (opportunities.size() > 0) {
                for (Opportunity opportunity : opportunities) {
                    EntityRESTHelper.deleteEntity(opportunity);
                }
            }
        }
    }

    @Before(value = "@ReadAllNotifications")
    public void clearNotifications() {
        NotificationsRESTHelper.markAllAsRead(  BaseSteps.getDefaultUserToken());
    }
    @Before(value = "@DeleteAllNotifications")
    public void deleteNotifications() {
        NotificationsRESTHelper.deleteAll(  BaseSteps.getDefaultUserToken());
    }
    @Before
    public void clearTestData() {
      logger.info("Pre-clearing test data...");
      String testDataSearchTerm="AT Company";
      new QuotesSteps().clearWWQuotes(testDataSearchTerm);
      new GenericSteps().clearEntities("opportunity",testDataSearchTerm);
      new GenericSteps().clearEntities("asset",testDataSearchTerm);
      //new GenericSteps().clearEntities("contact","AT");
      //new GenericSteps().clearEntities("address","Equipment");
      logger.info("Pre-clearing test data finished ...");
    }

    @After(value = "@ClearTestWWQuote")
    public void clearTestWWQuotes() {
        if (!ignoreCleanup()) {
            List<HashMap> existingSubmittedQuotes =  (List<HashMap>) QuotesRESTHelper.userGetsQuotes("submitted").extract().as(HashMap.class).get("data");
            List<WWQuote> wwQuotes= BaseSteps.currentWWQuotes.get();
            if (wwQuotes.size() > 0) {
                for (WWQuote wwQuote : wwQuotes) {
                    for (HashMap existingItem:existingSubmittedQuotes.stream().filter(it->it.toString().contains(wwQuote.id)).collect(Collectors.toList()) ){
                        QuotesRESTHelper.userUndoQuoteSubmission(existingItem.get("id").toString());
                    }
                    EntityRESTHelper.deleteEntity(wwQuote);
                }
            }
        }
    }

    @After(value = "@ClearTestQuote")
    public void clearTestQuotes() {
        if (!ignoreCleanup()) {
            List<Quote> quotes= BaseSteps.currentQuotes.get();
            if (quotes.size() > 0) {
                for (Quote quote : quotes) {
                    EntityRESTHelper.deleteEntity(quote);
                }
            }
        }
    }

    @After(value = "@ClearTestAddress")
    public void clearTestAddress() {
        if (!ignoreCleanup()) {
            List<Address> addresses= BaseSteps.currentAddresses.get();
            if (addresses.size() > 0) {
                for (Address address : addresses) {
                    EntityRESTHelper.deleteEntity(address);
                }
            }
        }
    }
    @After(value = "@ClearTestContact")
    public void clearTestContact() {
        if (!ignoreCleanup()) {
            List<Contact> contacts= BaseSteps.currentContacts.get();
            if (contacts.size() > 0) {
                for (Contact contact : contacts) {
                    EntityRESTHelper.deleteEntity(contact);
                }
            }
        }
    }
    @After(value = "@ClearTestDiscount")
    public void clearTestDiscount() {
        if (!ignoreCleanup()) {
            List<Discount> discounts= BaseSteps.currentDiscounts.get();
            if (discounts.size() > 0) {
                for (Discount discount : discounts) {
                    EntityRESTHelper.deleteEntity(discount);
                }
                BaseSteps.currentDiscounts.set( new ArrayList<>() );
            }
        }
    }

    @After(value = "@ClearTestCompany")
    public void clearTestCompany() {
        if (!ignoreCleanup()) {
            List<Company> companies= BaseSteps.currentCompanies.get();
            if (companies.size() > 0) {
                for (Company company : companies) {
                    EntityRESTHelper.deleteEntity(company);
                }
            }
        }
    }
    @After(value = "@ClearTestAsset")
    public void clearTestAsset() {
        if (!ignoreCleanup()) {
            List<Asset> assets= BaseSteps.currentAssets.get();
            if (assets.size() > 0) {
                for (Asset asset : assets) {
                    EntityRESTHelper.deleteEntity(asset);
                }
            }
        }
    }
    
    @After(value = "@ClearTestMargin")
    public void clearTestMargin() {
      if ( !ignoreCleanup() ) {
          for (Margin margin: BaseSteps.currentMargins.get()){
              if (margin.id == null) {
                  margin.id= EntityRESTHelper.getEntityIdByText(BasicEntity.BasicEntityTypeEnum.MARGIN,margin.getValue());
              }
              EntityRESTHelper.deleteEntity( margin );
          }
        BaseSteps.currentMargins.set( new ArrayList<>() );
      }
    }

    @After(value = "@ClearTestMarginByText")
    public void clearTestMarginByText() {
        if ( !ignoreCleanup() ) {
            for (Margin margin: BaseSteps.currentMargins.get()){
                EntityRESTHelper.deleteEntity( margin.withId( EntityRESTHelper.getEntityIdByText(BasicEntity.BasicEntityTypeEnum.MARGIN,margin.getValue())) );
            }
            BaseSteps.currentMargins.set( new ArrayList<>() );
        }
    }

    @After(value = "@ClearTestCountry")
    public void clearTestCountry() {
      if ( !ignoreCleanup() ) {
        BaseSteps.currentCountries.get()
          .stream()
          .forEach( i ->  EntityRESTHelper.deleteEntity( i ) );
        
        BaseSteps.currentCountries.set( new ArrayList<>() );
      }
    }

  @After(value = "@ClearTestVendor")
  public void clearTestVendor() {
    if ( !ignoreCleanup() ) {
      BaseSteps.currentVendors.get()
        .stream()
        .forEach( i ->  EntityRESTHelper.deleteEntity( i ) );
      
      BaseSteps.currentVendors.set( new ArrayList<>() );
    }
  }

}
