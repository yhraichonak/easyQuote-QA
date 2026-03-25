package com.amag.easyquote.at.api.entities;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Appointment extends BasicEntity {


    public String type;
    public String subject;
    public String details;
    public String startDate;
    public String dueDate;
    public List<String> users;
    public String location;
    public String reminder;

    public HashMap<String, String> linkedItems;
    public HashMap<String, String> files;

    public Appointment() {
        this.entityType = BasicEntityTypeEnum.APPOINTMENT;
    }

    @Override
    public Appointment initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.type = (String) setParameter(attributes.get("type"), null, this.type, doReplace);
            this.subject = (String) setParameter(attributes.get("subject"), null, this.subject, doReplace);
            this.details = (String) setParameter(attributes.get("details"), null, this.details, doReplace);
            this.startDate = (String) setParameter(attributes.get("start_date"), null, this.startDate, doReplace);
            this.dueDate = (String) setParameter(attributes.get("due_date"), null, this.dueDate, doReplace);
            this.users = (List<String>) setParameter(Arrays.asList(attributes.get("users").toString().split(",")), null, this.users, doReplace);
            this.location = (String) setParameter(attributes.get("location"), null, this.location, doReplace);
            this.reminder = (String) setParameter(attributes.get("reminder"), null, this.type, doReplace);
            this.linkedItems = (HashMap<String, String>) setParameter(attributes.get("linked_items"), null, this.linkedItems, doReplace);
            this.files = (HashMap<String, String>) setParameter(attributes.get("files"), null, this.files, doReplace);
            }
        return this;
    }
    public Appointment(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.APPOINTMENT;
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
            result.put("subject", subject);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }
}