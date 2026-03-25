@all @upload @PrepareRescueQuoteCustomer  @ClearTestOpportunity @ww @ClearTestData
@notification @rescue_quote_notification @ReadAllNotifications @ClearTestQuote @ClearTestWWQuote @localized
Feature: Ability to manage notifications for rescue quote

  Background:
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded

  Scenario Outline: User is able to see rescue quote tasks notification
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:[loc.PROFILE_EXTRA.TASKS]:app_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: The user creates rescue quote task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    And UI: User refreshes the page
    Then User verifies notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | false           | doesn't exist |
#      | at_task   | true            | exists        |
  @email
  Scenario Outline: User is able to see rescue quote tasks email notification
    Given Clear test mailbox
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:email_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: The user creates rescue quote task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    Then User verifies email notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | true            | exists        |
      | at_task   | false           | doesn't exist |

  Scenario Outline: User is able to see rescue quote appointments notification
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:[loc.PROFILE_EXTRA.APPOINTMENTS]:app_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: The user creates rescue quote appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    And UI: User refreshes the page
    Then User verifies notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_app   | false           | doesn't exist |
      | at_app   | true            | exists        |

  @email
  Scenario Outline: User is able to see quote appointments email notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:email_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: The user creates rescue quote appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    And UI: User refreshes the page
    Then User verifies email notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_app   | false           | doesn't exist |
      | at_app   | true            | exists        |

  Scenario Outline: User is able to see rescue quote status change notification
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.QUOTES]:app_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User sets Total Buy Price to "1100" for the rescue quote
    And UI: User sets Vendor to "Cisco" for the rescue quote
    And UI: User sets Country to "United Kingdom" for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded
    When UI: User fills rescue quotes mapping attributes
    """
    { "Service Level Description": {"mappedHeader":"Support Package Description"}}
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Review rescue quote page is loaded
    And UI: User rejects selected assets
    Then UI: User waits until Margins rescue quote page is loaded
    And UI: User clicks '[loc.QUOTE.MARGIN.SKIP]' button
    Then UI: User waits until Discounts rescue quote page is loaded
    And UI: User clicks '[loc.QUOTE.DISCOUNT.SKIP]' button
    Then UI: User waits until Additional Details rescue quote page is loaded
    And UI: User set pricing document to '[UNIQUE]' for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Preview rescue quote page is loaded
    And UI: User remembers rescue quote number
    And UI: User clicks '[loc.COMMON.SUBMIT]' button
    Then UI: User waits until Complete rescue quote page is loaded
    When UI: User submit quote with closing date '12/10/2022' and notes 'Custom additional notes'
    Then UI: User waits for success notification '[loc.QUOTE.SUBMIT.SUCCESS]'
    And UI: User waits until Submitted Quotes quote page is loaded
    Then User verifies notification "matches:(?s).*Quote.*has been submitted.*" <presence>
    And UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.UNDO]' button for the submitted rescue quote in the table
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits until Drafted Quotes quote page is loaded
    Then User verifies notification "matches:(?s).*Quote.*has been moved to drafted.*" <presence>
    Examples:
      | notification_on | presence       |
      | true            | exists         |
      | false           | doesn't exist |
  @email
  Scenario Outline: User is able to see rescue quote status change email notification
    Given Clear test mailbox
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.QUOTES]:email_notif:<notification_on>"]
    """
    And UI: User opens 'Quote Setup' rescue quote page
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User sets Total Buy Price to "1100" for the rescue quote
    And UI: User sets Vendor to "Cisco" for the rescue quote
    And UI: User sets Country to "United Kingdom" for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded
    When UI: User fills rescue quotes mapping attributes
    """
    { "Service Level Description": {"mappedHeader":"Support Package Description"}}
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Review rescue quote page is loaded
    And UI: User rejects selected assets
    Then UI: User waits until Margins rescue quote page is loaded
    And UI: User clicks '[loc.QUOTE.MARGIN.SKIP]' button
    Then UI: User waits until Discounts rescue quote page is loaded
    And UI: User clicks '[loc.QUOTE.DISCOUNT.SKIP]' button
    Then UI: User waits until Additional Details rescue quote page is loaded
    And UI: User set pricing document to '[UNIQUE]' for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Preview rescue quote page is loaded
    And UI: User remembers rescue quote number
    And UI: User clicks 'Submit' button
    Then UI: User waits until Complete rescue quote page is loaded
    When UI: User submit quote with closing date '12/10/2022' and notes 'Custom additional notes'
    Then UI: User waits for success notification 'Quote is successfully submitted'
    And UI: User waits until Submitted Quotes quote page is loaded
    Then User verifies email notification "matches:(?s).*Quote.*has been submitted.*" with subject "Quote Submitted Notification" <presence>
    And UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.UNDO]' button for the submitted rescue quote in the table
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits until Drafted Quotes quote page is loaded
    Then User verifies email notification "matches:(?s).*Quote.*has been moved to drafted.*" with subject "Quote Unravelled Notification" <presence>
    Examples:
      | notification_on | presence       |
      | true            | exists         |
      | false           | doesn't exist |
