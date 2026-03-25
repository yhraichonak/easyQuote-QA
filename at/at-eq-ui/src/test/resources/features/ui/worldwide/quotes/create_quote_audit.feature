@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_audit @clearTestDiscount @ClearTestData @ww @localized
Feature: Ability to create worldwide quotes - Tasks

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page

  Scenario: User is able to see audit data for appointment
  And UI: The user creates appointment
    """
    { "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User waits for success notification
   Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
   And UI: User verifies audit table contains item '(?s).*created.*QA Automation.*\d\d/\d\d/\d\d\d\d.*at_appointment_subject.*'

  Scenario: User is able to see audit data for note
    When UI: The user creates note 'at_test_note'
    And UI: User waits for success notification
    Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
    And UI: User verifies audit table contains item '(?s).*created.*Note.*at_test_note.*QA Automation.*\d\d/\d\d/\d\d\d\d.*'

  Scenario: User is able to see audit data for document
    Given UI: The user creates document 'Maintenance Contract' from file 'testdata/Contacts.xlsx'
    When UI: User waits for success notification
    Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
    And UI: User verifies audit table contains item '(?s).*(created|updated).*Attachment.*Contacts.xlsx .*QA Automation.*\d\d/\d\d/\d\d\d\d.*'

  Scenario: User is able to see audit data for tasks
    And UI: The user creates task
    """
    {
          "name":"at_task_name", "expiry_date":"10/27/2023, 4:19 PM", "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)","details":"some details",
          "status":"Waiting",
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
    And UI: User verifies audit table contains item '(?s).*(C|c)reated.*at_task_name.*QA Automation.*\d\d/\d\d/\d\d\d\d.*'

  Scenario: User is able to search audit data
    And UI: The user creates appointment
    """
    { "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User waits for success notification
    And Wait for 2 seconds
    Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
    When UI: User searches for items by query 'at_appointment_subject'
    And UI: User verifies audit table contains item '(?s).*created.*at_appointment_subject.*QA Automation.*\d\d/\d\d/\d\d\d\d.*'
    When UI: User searches for items by query 'nonexistent'
    Then UI: User verifies that audit data table is empty

  Scenario Outline: User is able to export audit data
    And UI: The user creates appointment
    """
    { "subject":"at_appointment_subject", "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    And UI: User waits for success notification
    Then UI: The user navigate to "[loc.APP.AUDIT]" tab of the quote
    When UI: Verify user can export audit data as <format>
    Examples:
      | format |
      | PDF    |
      | CSV    |