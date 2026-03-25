package com.amag.easyquote.at.ui.modules.sidebar;

import com.amag.easyquote.at.api.entities.Attachment;
import com.amag.easyquote.at.ui.modules.CreateAttachmentDialog;import com.amag.easyquote.at.ui.modules.CreateNoteDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;


public class AttachmentsModule
{

    public AttachmentsModule(){}

    public AttachmentsModule addAttachment(Attachment attachemnt){
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.ADD"));
        new CreateAttachmentDialog().fillAttachment(attachemnt).doCreate();
        return this;
    }
}