package com.amag.easyquote.at.ui.modules.pipeline;


import com.codeborne.selenide.SelenideElement;
public class PipelineCard
{

    public SelenideElement element;

    public PipelineCard(SelenideElement container){
        element=container;
    }
    public SelenideElement getTitle(){
       return element.find("mat-card-subtitle");
   }
    public SelenideElement getStatus(){
        return element.find("mat-card-subtitle>i");
    }
    public SelenideElement getValue(){
        return element.find("mat-card-content div.pop-pt");
    }
    public  SelenideElement getRank(){
        return element.find("mat-card-content div.pop-pt.text-right");
    }
}



