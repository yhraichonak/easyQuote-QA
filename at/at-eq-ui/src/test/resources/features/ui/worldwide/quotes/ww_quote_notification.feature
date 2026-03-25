@all @ClearTestWWQuote @upload @ClearTestOpportunity @ww @ClearTestData  @ww_quote_notification @notification @ReadAllNotifications @localized
Feature: Ability to manage notifications for worldwide opportunity

  @email
  Scenario Outline: User is able to see quote tasks email notification
    Given Clear test mailbox
    And  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:email_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    And UI: The user creates quote task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    Then User verifies email notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | true            | exists        |
      | at_task   | false           | doesn't exist |

  Scenario Outline: User is able to see quote tasks notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:[loc.PROFILE_EXTRA.TASKS]:app_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: The user creates opportunity task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """

    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    Then User verifies notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | false           | doesn't exist |
      | at_task   | true            | exists        |
  @email
  Scenario Outline: User is able to see quote appointments email notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:email_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
  And UI: The user creates quote appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    Then User verifies email notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_app   | false           | doesn't exist |
      | at_app   | true            | exists        |


  Scenario Outline: User is able to see quote appointments notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:[loc.PROFILE_EXTRA.APPOINTMENTS]:app_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: The user creates quote appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    Then User verifies notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_opp   | false           | doesn't exist |
      | at_opp   | true            | exists        |
  @email
  Scenario Outline: User is able to see quote ownership notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.QUOTES]:email_notif:<notification_on>","[loc.PROFILE_EXTRA.OPPORTUNITIES]:email_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: The user changes the quote owner to "[prop.altUser]" user
    And UI: The user resets the quote owner from "[prop.altUser]" user
    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    Then User verifies email notification "You are the new owner" <presence>
    Examples:
      | notification_on | presence      |
      | false           | doesn't exist |
      | true            | exists        |

  Scenario Outline: User is able to see WW quote ownership notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.QUOTES]:app_notif:<notification_on>"]
    """
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: The user changes the quote owner to "[prop.altUser]" user
    And UI: The user resets the quote owner from "[prop.altUser]" user
    And UI: User opens '[loc.WW.PACK.GO.SETUP]' quote page
    Then User verifies notification "matches:(?s).*You are the new owner of the.*quote.*" <presence>
    Examples:
      | notification_on | presence      |
      | false           | doesn't exist |
      | true            | exists        |


  Scenario Outline: User is able to see WW quote status change notification
   Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
   And UI: User is logged into system
   And  UI: User opens Profile page
   And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.QUOTES]:app_notif:<notification_on>"]
    """
   When UI: User opens Opportunity quote page
   And UI: User changes End customer to 'AT Company [INDEX]'
   And UI: User changes Primary Account Contact to 'mail.com'
   And UI: User refreshes the page
   And UI: User clicks '[loc.COMMON.NEXT]' button
   And UI: User waits until Quote Setup quote page is loaded
   And UI: User clicks '[loc.COMMON.NEXT]' button
   And UI: User waits until Assets Creation quote page is loaded
   And UI: User clear assets
   And UI: User clicks Add Asset button
   And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2022",
        "serviceLevel":"service", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"USD - US Dollar",
        "margin":"0", "exchangeMargin":"0", "country":"US - United States", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
   And UI: User clicks '[loc.COMMON.NEXT]' button
   And UI: User waits until Assets Review quote page is loaded
   And UI: User accepts selected assets
   And UI: User waits until Margin & Tax quote page is loaded
   And UI: User clicks '[loc.COMMON.NEXT]' button
   And UI: User waits until Discount quote page is loaded
   And UI: User clicks '[loc.COMMON.NEXT]' button
   And UI: User waits until Preview quote page is loaded
   And UI: User remembers quote number
   And UI: User clicks '[loc.WW.BUTTON.SUBMIT_QUOTE]' button
   And UI: User waits until Complete quote page is loaded
   When UI: User submit quote with closing date '12/10/2023' and notes 'Custom additional notes'
   Then UI: User waits for success notification '[loc.WW.PACK.SUBMIT.SUBMIT_SUCCESS]'
   And UI: User waits until Submitted Quotes quote page is loaded
   Then User verifies notification "matches:(?s).*Quote.*has been submitted.*" <presence>
   And UI: User verifies that the submitted quote is present in the table
   And UI: User clicks '[loc.WW.BUTTON.UNDO]' button for the submitted quote in the table
   And UI: User clicks '[loc.COMMON.YES]' button
   And Wait for 2 seconds
   And UI: User waits until Drafted Quotes quote page is loaded
   Then User verifies notification "matches:(?s).*Quote.*has been moved to drafted.*" <presence>
   Examples:
     | notification_on | presence       |
     | true            | exists         |
     | false           | doesn't exist |
