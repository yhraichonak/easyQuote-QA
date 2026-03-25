package com.amag.easyquote.at.ui.modules.address;
import com.amag.easyquote.at.ui.modules.BaseDialog;
import com.codeborne.selenide.Selenide;

public class EditAddressDialog extends BaseDialog
{

    public EditAddressDialog() {
        this.dialogElement = Selenide.$("app-mod-edit-address");
    }
    public EditAddressDialog setDefault() {
        dialogElement.find("input#is_default").setSelected(true);
        doUpdate();
        return this;
    }


    public EditAddressDialog doUpdate() {
        dialogElement.find("button[type='submit']").click();
        return this;
    }
}