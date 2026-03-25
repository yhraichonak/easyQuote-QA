package com.amag.easyquote.at.api.entities;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Task extends BasicEntity {

    public String name;
    public String type;
    public String reminder;
    public String recurrence;
    public List<String> users;
    public String dueDate;
    public String priority;
    public String details;
    public String status;
    public HashMap<String, String> files;
    public Task() {
        this.entityType = BasicEntityTypeEnum.TASK;
    }

   public Task withName(String nameValue){
        this.name=nameValue;
        return this;
   }
    @Override
    public Task initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.name = (String) setParameter(attributes.get("name"), null, this.name, doReplace);
            this.type = (String) setParameter(attributes.get("type"), null, this.type, doReplace);
            this.dueDate = (String) setParameter(attributes.get("expiry_date"), null, this.dueDate, doReplace);
            this.priority = (String) setParameter(attributes.get("priority"), null, this.priority, doReplace);
            this.users = (List<String>) setParameter(Arrays.asList(attributes.get("users").toString().split(",")), null, this.users, doReplace);
            this.details = (String) setParameter(attributes.get("details"), null, this.details, doReplace);
            this.status = (String) setParameter(attributes.get("status"), null, this.status, doReplace);
            this.files = (HashMap<String, String>) setParameter(attributes.get("files"), null, this.files, doReplace);
            this.reminder = (String) setParameter(attributes.get("reminder"), null, this.type, doReplace);
            this.recurrence = (String) setParameter(attributes.get("recurrence"), null, this.type, doReplace);
        }
        return this;
    }
    public Task(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.TASK;
        initEntityFromMap(attributes,true);
    }
    @Override
    public String asJSONString() {
        String resultString;
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("name", name);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }
}