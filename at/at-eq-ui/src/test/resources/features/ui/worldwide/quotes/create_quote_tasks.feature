@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_tasks @clearTestDiscount @ClearTestData @ww @localized
Feature: Ability to create worldwide quotes - Tasks

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page

  Scenario Outline: User is able to create quote task
    And UI: The user creates task
    """
    {
          "name":"at_task_name",
          "expiry_date":"10/27/2023, 4:19 PM",
          "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)",
          "details":"some details",
          "status":"Waiting",
          "type":"<taskType>",
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    And UI: User waits for success notification
   Then UI: User verifies that task 'at_task_name' exists on data table with attributes
    """
    { "[loc.TASK.NAME]":"at_task_name", "[loc.TASK.DUE]":"10/27/23, 4:19 PM", "[loc.TASK.PRIORITY]":"Low","[loc.TASK.ASSIGNEE]":"QA Automation",
      "[loc.TASK.OWNER]":"QA Automation","[loc.TASK.CREATED]":"[TODAY.MM/dd/yyyy]", "[loc.TASK.STATUS]":"Waiting", "[loc.TASK.TYPE]":"<taskType>"}
    """
    Examples:
      | taskType         |
      | Call             |
      | Email            |
      | Task             |
      | Renewal Reminder |

  Scenario: User is not able to create quote task with empty name
    And UI: The user creates task
    """
    { "name":"","priority":"Low","users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)"}
    """
    Then UI: Verify that page contains validation error "[loc.FORM.NAME]"
    And UI: Verify that the dialog button '[loc.COMMON.ADD]' is disabled

  Scenario: User is able to view quote task
    And UI: The user creates task
    """
    {
          "name":"at_task_name", "expiry_date":"10/27/2023, 4:19 PM", "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)", "details":"some details",
          "status":"Waiting", "type":"Call","reminder":"1/1/2025, 1:00 PM",
          "recurrence":"Weekly;Repeat every 3 on Friday;Starts on 01/01/2025;Ends after 3 repeats",
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    And UI: User waits for success notification
    And UI: User views task 'at_task_name'
    Then UI: The user verifies task details
    """
    { "[loc.TASK.NAME]":"at_task_name", "[loc.QUOTE.ADD.DETAILS]":"some details", "[loc.TASK.DUE]":"10/27/23, 4:19 PM", "[loc.TASK.PRIORITY]":"Low","[loc.TASK.ASSIGNEE]":"QA Automation",
      "[loc.TASK.OWNER]":"QA Automation","[loc.TASK.CREATED]":"[TODAY.MM/dd/yyyy]", "[loc.TASK.STATUS]":"Waiting", "[loc.TASK.TYPE]":"Call",
       "[loc.TASK.RECURRENCE]":"(?s)Weekly.Repeat every.3 on Friday.*Starts on.*01.01.25.*Ends.*3 repeats.*",
       "[loc.TASK.REMINDER]":"(?s).*01/01/2025.*",
       "Files":[".*Contacts.xlsx.*Email.*",
                ".*Accounts.xlsx.*Proof of delivery.*"]
    }
    """

  Scenario: User is able to delete quote task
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
    And UI: User deletes task 'at_task_name'
    And UI: User waits for success notification
    And UI: wait for spinner disappears
  Then UI: User verifies that task 'at_task_name' disappeared from data table


  Scenario: User is able to update quote task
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
    And UI: The user updates task "at_task_name" with attributes
    """
        {
          "name":"at_task_name_updated", "expiry_date":"10/27/2024, 4:19 PM", "priority":"High",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)","details":"some details updated",
          "status":"Waiting",
          "files":{"testdata/Contacts.xlsx":"Email",
                   "testdata/Accounts.xlsx":"Proof of delivery"}
    }
    """
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    Then UI: User verifies that task 'at_task_name_updated' exists on data table with attributes
    """
    { "[loc.TASK.NAME]":"at_task_name_updated", "[loc.TASK.DUE]":"10/27/24, 4:19 PM", "[loc.TASK.PRIORITY]":"High"}
    """

  Scenario: User is not able to update quote task with empty name
    And UI: The user creates task
    """
    {
          "name":"at_task_name", "expiry_date":"10/27/2023, 4:19 PM", "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)","details":"some details",
           "status":"Waiting",   "files":{"testdata/Contacts.xlsx":"Email"}
    }
    """
    And UI: The user updates task "at_task_name" with attributes
    """
         { "name":"","users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)", "priority":"Low"}
    """
   Then UI: User waits for error notification 'The name field is required.'

  Scenario: User is able to search quote task
    And UI: The user creates task
    """
    {
          "name":"at_task_name", "expiry_date":"10/27/2023, 4:19 PM", "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)","details":"some details",
           "status":"Waiting",   "files":{"testdata/Contacts.xlsx":"Email"}
    }
    """
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    When UI: User searches for task by query 'at_task_name'
    Then UI: User verifies that task 'at_task_name' exists on data table with attributes
 """
    { "[loc.TASK.NAME]":"at_task_name", "[loc.TASK.DUE]":"10/27/23, 4:19 PM", "[loc.TASK.PRIORITY]":"Low"}
    """
  When UI: User searches for task by query 'nonexistent'
  Then UI: User verifies that data table is empty

  Scenario: User is able to see quote task audit log
    And UI: The user creates task
    """
    {
          "name":"at_task_name", "expiry_date":"10/27/2023, 4:19 PM", "priority":"Low",
          "users":"QA Automation  (eq.qa.at+user[INDEX]@gmail.com)","details":"some details",
           "status":"Waiting",   "files":{"testdata/Contacts.xlsx":"Email"}
    }
    """
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    And UI: User views audit for task 'at_task_name'
   And UI: User verifies audit dialog contains item '(?s).*created.*at_task_name.*QA Automation.*\d\d/\d\d/\d\d\d\d.*'
