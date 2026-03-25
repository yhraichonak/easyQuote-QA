@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_appointments @clearTestDiscount @ClearTestData @ww @localized
Feature: Ability to create worldwide quotes - Appointments

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page

  Scenario Outline: User is able to create quote appointment
    And UI: The user creates appointment
    """
    {
          "type":"<quoteType>",
          "subject":"at_appointment_subject",
          "details":"some details",
          "start_date":"10/27/2023, 4:19 PM",
          "due_date":"10/27/2024, 4:19 PM",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)",
          "location":"at_appointment_location",
          "reminder":"10 minutes before",
          "linked_items":{"AT Company [INDEX]":"[loc.APP.ACCOUNT]",
                          "AT Lastname":"[loc.APP.CONTACT]",
                          "at_opp_[INDEX]":"[loc.APP.OPPORTUNITY]"},
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    And UI: User waits for success notification '[loc.APP.APP_CREATED]'
    Then UI: User verifies that appointment 'at_appointment_subject' exists on data table with attributes
    """
    { "[loc.APP.SUBJECT]":"at_appointment_subject", "[loc.APP.START]":"10/27/2023 4:19 PM", "[loc.APP.END]":"10/27/2024 4:19 PM", "[loc.APP.OWNER]":"QA Automation",
      "[loc.APP.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """
    Examples:
      | quoteType   |
      | Appointment |
      | Lunch       |

  Scenario: User is not able to create quote appointment with empty subject
    And UI: The user creates appointment
    """
    { "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    Then UI: Verify that page contains validation error "[loc.FORM.SUBJECT]"
    And UI: Verify that the dialog button '[loc.COMMON.ADD]' is disabled

  Scenario: User is able to update quote appointment
    And UI: The user creates appointment
    """
    { "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: The user updates appointment "at_appointment_subject" with attributes
    """
         { "type":"Lunch",
          "subject":"at_appointment_subject_edit",
          "details":"some details",
          "start_date":"10/27/2023, 4:19 PM",
          "due_date":"10/27/2024, 4:19 PM",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)",
          "location":"at_appointment_location",
          "reminder":"10 minutes before",
          "linked_items":{"AT Company [INDEX]":"[loc.APP.ACCOUNT]",
                          "AT Lastname":"[loc.APP.CONTACT]",
                          "at_opp_[INDEX]":"[loc.APP.OPPORTUNITY]"},
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    And UI: User waits for success notification '[loc.APP.APP_UPDATED]'
    And UI: wait for spinner disappears
    Then UI: User verifies that appointment 'at_appointment_subject_edit' exists on data table with attributes
      """
    { "[loc.APP.START]":"10/27/2023 4:19 PM", "[loc.APP.END]":"10/27/2024 4:19 PM", "[loc.APP.OWNER]":"QA Automation","[loc.APP.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """

  Scenario: User is not able to update quote appointment with empty subject
    And UI: The user creates appointment
    """
    { "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: The user updates appointment "at_appointment_subject" with attributes
    """
         { "subject":"","users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    Then UI: Verify that page contains validation error "[loc.FORM.SUBJECT]"
    And UI: Verify that the dialog button '[loc.COMMON.UPDATE]' is disabled

  Scenario: User is able to view appointment
    And UI: The user creates appointment
    """
    {
          "type":"Lunch",
          "subject":"at_appointment_subject",
          "details":"some details",
          "start_date":"10/27/2023, 4:19 PM",
          "due_date":"10/27/2024, 4:19 PM",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)",
          "location":"at_appointment_location",
          "reminder":"10 minutes before",
          "linked_items":{"AT Company [INDEX]":"[loc.APP.ACCOUNT]",
                          "AT Lastname":"[loc.APP.CONTACT]",
                          "at_opp_[INDEX]":"[loc.APP.OPPORTUNITY]"},
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """

    And UI: User views appointment 'at_appointment_subject'
    Then UI: The user verifies appointment details
    """
    { "Subject":"at_appointment_subject", "Detail":"some details", "Dates":"matches:10/27/2023 4:19 PM.*10/27/2024 4:19 PM",
      "Assignee":"QA Automation","Location": "at_appointment_location", "Type":"Lunch",
      "Reminder":"(?s).*10/27/2023 4:09 PM.*", "Linked items":"AT Lastname.*at_opp_[INDEX].*AT Company [INDEX]",
      "Files":[".*Contacts.xlsx.*Email.*",".*Accounts.xlsx.*Proof of delivery.*"]
    }
    """

  Scenario: User is able to delete appointment
    And UI: The user creates appointment
    """
    {"subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User deletes appointment 'at_appointment_subject'
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    Then UI: User verifies that appointment 'at_appointment_subject' disappeared from data table

  Scenario: User is able to search quote appointment
    And UI: The user creates appointment
    """
    {  "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    When UI: User searches for appointment by query 'at_appointment_subject'
    Then UI: User verifies that appointment 'at_appointment_subject' exists on data table with attributes
 """
    { "[loc.APP.START]":"[TODAY.MM/dd/yyyy], "[loc.APP.END]":"[TODAY.MM/dd/yyyy], "[loc.APP.OWNER]":"QA Automation","[loc.APP.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """
    When UI: User searches for appointment by query 'nonexistent'
    Then UI: User verifies that data table is empty

  Scenario: User is able to see quote appointment audit log
    And UI: The user creates appointment
    """
    {  "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    And UI: User views audit for appointment 'at_appointment_subject'
    And UI: User verifies audit dialog contains item '(?s).*created.*QA Automation.*\d\d/\d\d/\d\d\d\d.*at_appointment_subject.*'