package com.amag.easyquote.at.api.steps;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.amag.easyquote.at.utils.rest.QuotesRESTHelper;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class QuotesSteps extends BaseSteps {
    private static final Logger logger = LoggerFactory.getLogger(QuotesSteps.class);


    @When("^Drafted worldwide quotes with text '(.*)' absent on system$")
    public void clearWWQuotes(String itemText) {
        List<HashMap> existingSubmittedQuotes =  (List<HashMap>) QuotesRESTHelper.userGetsQuotes("submitted").extract().as(HashMap.class).get("data");
        for (HashMap existingItem:existingSubmittedQuotes.stream().filter(it->it.toString().contains(itemText)).collect(Collectors.toList()) ){
          QuotesRESTHelper.userUndoQuoteSubmission(existingItem.get("id").toString());
        }
        List<HashMap> existingDraftedQuotes =  (List<HashMap>) QuotesRESTHelper.userGetsQuotes("drafted").extract().as(HashMap.class).get("data");
        for (HashMap existingItem:existingDraftedQuotes.stream().filter(it->it.toString().contains(itemText)).collect(Collectors.toList()) ){
            EntityRESTHelper.deleteEntity(new BasicEntity().withId(existingItem.get("id").toString()).withType(BasicEntity.BasicEntityTypeEnum.WW_QUOTE));
        }
    }

    @When("^User adds asset to the quote$")
    public  void addAssetToTheQuote(String assetAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(assetAttributes));
        WWQuote currentQuote= (WWQuote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE);
        QuotesRESTHelper.userAddsAssetToTheQuote(currentQuote.id, Arrays.asList(new Asset(parameterMap)));
         }
}
