package com.amag.easyquote.at.ui.modules.sidebar;

import com.amag.easyquote.at.api.entities.Note;
import com.amag.easyquote.at.ui.modules.CreateNoteDialog;
import com.amag.easyquote.at.ui.modules.EditNoteDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;

public class NotesModule
{
    public NotesModule(){}

    public NotesModule addNote(Note note){
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
        new CreateNoteDialog().fillNotes(note.text).doAdd();
        return this;
    }

    public NotesModule editNote(String origNote, String note){
        BasicPage.getDataTable().clickRowMenu(origNote,LocalizationHelper.getLocValue("COMMON.MODIFY"));
        new EditNoteDialog().fillNotes(note).doUpdate();
        return this;
    }
}



