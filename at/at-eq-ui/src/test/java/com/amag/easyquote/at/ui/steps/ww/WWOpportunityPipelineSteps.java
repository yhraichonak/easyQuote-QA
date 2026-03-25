package com.amag.easyquote.at.ui.steps.ww;

import com.amag.easyquote.at.ui.modules.pipeline.PipelineCard;
import com.amag.easyquote.at.ui.pages.worldwide.OpportunitiesPipelinePage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import io.cucumber.java.en.Then;

public class WWOpportunityPipelineSteps extends BaseSteps {
    @Then("^UI: User verifies opportunity \"(.*)\" is present in the pipeline under column \"([^\"]*)\"$")
    public ElementsCollection verifyOpportunityInPipeline(String text, String column) {
        text = processParameter(text);
        ElementsCollection columnCards = OpportunitiesPipelinePage.getPage().columnCards(column);
       return columnCards.shouldHave(CollectionCondition.texts(text));
    }
    @Then("^UI: User verifies opportunity \"(.*)\" is present in the pipeline under column \"(.*)\" with value \"(.*)\" and rank \"(.*)\"$")
    public void verifyOpportunityAttributesInPipeline(String text, String column, String value, String rank) {
       PipelineCard pipelineCard= OpportunitiesPipelinePage.getPage().getColumnCardElement(column,processParameter(text));
       pipelineCard.getValue().shouldHave(Condition.matchText(value));
       pipelineCard.getRank().shouldHave(Condition.matchText(rank));
    }
}
