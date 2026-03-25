package com.amag.easyquote.at.api.entities;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Note extends BasicEntity {

    public String text;

    public Note() {
        this.entityType = BasicEntityTypeEnum.NOTE;
    }

    @Override
    public Note initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.text = (String) setParameter(attributes.get("text"), null, this.text, doReplace);
        }
        return this;
    }

    public Note(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.NOTE;
        initEntityFromMap(attributes, true);
    }
    public Note(String note) {
        this.entityType = BasicEntityTypeEnum.NOTE;
        this.text=note;
    }
    @Override
    public String asJSONString() {
        String resultString;
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("text", text);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }
}