package com.amag.easyquote.at.ui.steps;

import com.amag.easyquote.at.api.entities.Note;
import com.amag.easyquote.at.ui.modules.sidebar.NotesModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteCommonPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.$;

public class NoteSteps extends BaseSteps {


    @When("^UI: The user creates note '(.*)'$")
    public static void the_user_creates_note(String note) {
        Note newNote=new Note(note);
        CreateWWQuoteCommonPage page= BasicPage.getPage(CreateWWQuoteCommonPage.class);
        page.openTopTab(LocalizationHelper.getLocValue("OPP.TAB.NOTES"));
        new NotesModule().addNote(new Note(note));
        page.waitForSpinnerDisappears();
        addCurrentEntity(newNote);
        Selenide.sleep(1000);
    }
    @When("^UI: The user updates note \"(.*)\" to \"(.*)\"")
    public static void the_user_update_task(String note, String newNoteString) {
        Note newNote=new Note(newNoteString);
        BasicPage.getPage(CreateWWQuoteCommonPage.class).openTopTab(LocalizationHelper.getLocValue("OPP.TAB.NOTES"));
        new NotesModule().editNote(note, newNoteString);
        addCurrentEntity(newNote);
    }

}
