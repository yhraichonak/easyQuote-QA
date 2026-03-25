package com.amag.easyquote.at.api.entities;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.HashMap;

public class Attachment extends BasicEntity {

    public String type;
    public String file;

    public Attachment() {
        this.entityType = BasicEntityTypeEnum.ATTACHMENT;
    }

    @Override
    public Attachment initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.type = (String) setParameter(attributes.get("type"), null, this.type, doReplace);
            this.file = (String) setParameter(attributes.get("file"), null, this.file, doReplace);
        }
        return this;
    }

    public Attachment(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.ATTACHMENT;
        initEntityFromMap(attributes, true);
    }
    public Attachment withName(String name){
        this.type=name;
        return this;
    }

    public String getFileName(){
        return new File(file).getName();
    }
    public Attachment withFile(String file){
        this.file=file;
        return this;
    }

    @Override
    public String asJSONString() {
        String resultString;
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("type", type);
            result.put("file", file);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }
}