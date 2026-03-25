@all @upload @ww @ClearTestData  @company_notification @notification @ReadAllNotifications @localized
Feature: Ability to manage notifications for company

  Background:
    Given  UI: User is logged into system

  Scenario Outline: User is able to see company appointments notification
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:[loc.PROFILE_EXTRA.APPOINTMENTS]:app_notif:<notification_on>"]
    """
    And UI: The user creates company appointment with attributes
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
  Scenario Outline: User is able to see company appointments email notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:email_notif:<notification_on>"]
    """
    And UI: The user creates company appointment with attributes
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

  Scenario Outline: User is able to see company tasks notification
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:[loc.PROFILE_EXTRA.TASKS]:app_notif:<notification_on>"]
    """
    And UI: The user creates company task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    And UI: User refreshes the page
    Then User verifies notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | false           | doesn't exist |
      | at_task   | true            | exists        |
   @email
  Scenario Outline: User is able to see company tasks email notification
    Given Clear test mailbox
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACTIVITIES]:email_notif:<notification_on>"]
    """

    And UI: The user creates company task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    Then User verifies email notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | false           | doesn't exist |
      | at_task   | true            | exists        |

  @ClearTestCompany @email
  Scenario Outline: User is able to see company ownership email notification
    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"account_name invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"account_name hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "account_name_contact@mail.com"}
    """
    And The company has been configured
    """
    { "type":"External","name":"at_company_[UNIQUE]","category":"End User", "vat":"[UNIQUE]",
      "vat_type":"VAT Number","email": "hardware@mail.com","source": "S4", "vendor": "Cisco",
        "addresses": "account_name invoice address,account_name hardware address", "contacts": "account_name_contact@mail.com"}
    """
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACCOUNTS_CONTACTS]:email_notif:<notification_on>"]
    """
    And UI: The user changes the company owner to "[prop.altUser]" user
    And UI: The user resets the company owner from "[prop.altUser]" user
    Then User verifies email notification "matches:(?s).*You are the new owner of the.*at_company.*" with subject "Ownership changed" <presence>
    Examples:
      | notification_on | presence      |
      | true            | exists        |
      | false           | doesn't exist |

  @ClearTestCompany
  Scenario Outline: User is able to see company ownership notification
    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"account_name invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"account_name hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "account_name_contact@mail.com"}
    """
    And The company has been configured
    """
    { "type":"External","name":"at_company_[UNIQUE]","category":"End User", "vat":"[UNIQUE]",
      "vat_type":"VAT Number","email": "hardware@mail.com","source": "S4", "vendor": "Cisco",
        "addresses": "account_name invoice address,account_name hardware address", "contacts": "account_name_contact@mail.com"}
  """
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.ACCOUNTS_CONTACTS]:app_notif:<notification_on>"]
    """
    And UI: The user changes the company owner to "[prop.altUser]" user
    And UI: The user resets the company owner from "[prop.altUser]" user
    When UI: User refreshes the page
    Then User verifies notification "matches:(?s).*You are the new owner of the.*at_company.*" <presence>
    Examples:
      | notification_on | presence      |
      | true            | exists        |
      | false           | doesn't exist |