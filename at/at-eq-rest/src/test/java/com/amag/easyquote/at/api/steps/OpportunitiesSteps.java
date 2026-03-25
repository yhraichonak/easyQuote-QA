package com.amag.easyquote.at.api.steps;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.rest.CompanyRESTHelper;
import com.amag.easyquote.at.utils.rest.OpportunityRESTHelper;
import com.amag.easyquote.at.utils.rest.QuotesRESTHelper;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class OpportunitiesSteps extends BaseSteps {
    private static final Logger logger = LoggerFactory.getLogger(OpportunitiesSteps.class);


    @When("^(Global |)Worldwide quote is created form opportunity from file '(.*)'$")
    public void wwQuoteCreatedForOpportunityFromPipelinerDataFile(String isGlobal,  String pipelinerDataFile) {
           List<HashMap> opportunities = OpportunityRESTHelper.userUploadOpportunity(FileHelper.getResourceFile("testdata/" + processParameter(pipelinerDataFile)));
           OpportunityRESTHelper.userSaveOpportunities(opportunities.stream().map(it -> it.get("id").toString()).collect(Collectors.toList()));
           CompanyRESTHelper.clearUnverifiedCompanyContacts(new Company( BaseSteps.commonCompanyName));
//           CompanyRESTHelper.clearEmptyCompanyAddresses(new Company( BaseSteps.commonCompanyName) );
           HashMap wwQuote = QuotesRESTHelper.userCreatesQuotes(opportunities.get(0).get("id").toString(), "pack");
           WWQuote quote = (WWQuote) new WWQuote().withId(wwQuote.get("id").toString());
           Opportunity opportunity = (Opportunity) new Opportunity().withId(wwQuote.get("opportunity_id").toString());
           addCurrentEntity(quote);
           addCurrentEntity(opportunity);
    }

    @When("^Worldwide( | contract )quote is prepared$")
    public void wwQuotePrepared(String quoteType) {
        String opportunityFileName=quoteType.contains("contract")?
                ("testdata/parallel/Opportunities-contract-"+currentForkIndex+".xlsx"):
                ("testdata/parallel/Opportunities-"+currentForkIndex+".xlsx");
        wwQuotePreparedFromFile(quoteType, opportunityFileName);
    }

    @When("^Worldwide( | contract )quote is prepared from file '(.*)'$")
    public void wwQuotePreparedFromFile(String quoteType,String file) {
        List<HashMap> opportunities = OpportunityRESTHelper.userUploadOpportunity(FileHelper.getResourceFile(processParameter(file)));
        OpportunityRESTHelper.userSaveOpportunities(opportunities.stream().map(it -> it.get("id").toString()).collect(Collectors.toList()));
//        CompanyRESTHelper.clearEmptyCompanyAddresses(new Company( BaseSteps.commonCompanyName));
        CompanyRESTHelper.clearUnverifiedCompanyContacts(new Company( BaseSteps.commonCompanyName));
        HashMap wwQuote = QuotesRESTHelper.userCreatesQuotes(opportunities.get(0).get("id").toString(), quoteType.contains("contract")?"contract":"pack");
        WWQuote quote = (WWQuote) new WWQuote().withId(wwQuote.get("id").toString());
        Opportunity opportunity = (Opportunity) new Opportunity().withId(wwQuote.get("opportunity_id").toString());
        addCurrentEntity(quote);
        addCurrentEntity(opportunity);
    }

    @When("^Worldwide quote opportunity is prepared$")
    public void wwQuoteOpportunityPrepared() {
        List<HashMap> opportunities = OpportunityRESTHelper.userUploadOpportunity(FileHelper.getResourceFile("testdata/parallel/Opportunities-"+currentForkIndex+".xlsx"));
        OpportunityRESTHelper.userSaveOpportunities(opportunities.stream().map(it -> it.get("id").toString()).collect(Collectors.toList()));
        Opportunity opportunity = new Opportunity(new HashMap(){{
            put("id",opportunities.get(0).get("id"));
            put("project_name",opportunities.get(0).get("project_name"));
        }});
        addCurrentEntity(opportunity);
    }
}
