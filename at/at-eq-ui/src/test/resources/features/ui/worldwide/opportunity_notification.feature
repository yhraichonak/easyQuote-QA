@all @upload @ClearTestOpportunity @ww @ClearTestData  @opportunity_notification @notification @ReadAllNotifications
@localized
Feature: Ability to manage notifications for opportunity
  @email
  Scenario Outline: User is able to see opportunity tasks email notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:email_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    And UI: The user creates opportunity task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    Then User verifies email notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | true            | exists        |
      | at_task   | false           | doesn't exist |

  Scenario Outline: User is able to see opportunity tasks notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:[loc.PROFILE_EXTRA.TASKS]:app_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    And UI: The user creates opportunity task with attributes
   """
  { "name": "<task_name>", "activity_type": "Call", "priority": "1", "expiry_date": "2024-02-28 16:16:46",
    "users": [], "files": {}, "attachments": [], "content": { "details": "<p>details</p>", "status": "Not Started"}}
    """
    When UI: User opens the opportunity update page
    Then User verifies notification "New Call [<task_name>] created" <presence>
    Examples:
      | task_name | notification_on | presence      |
      | at_task   | false           | doesn't exist |
      | at_task   | true            | exists        |
  @email
  Scenario Outline: User is able to see opportunity appointments email notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
#    And UI: User reset email notification settings
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:email_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
  And UI: The user creates opportunity appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    Then User verifies email notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_app   | false           | doesn't exist |
      | at_app   | true            | exists        |


  Scenario Outline: User is able to see opportunity appointments notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE.ACTIVITIES]:[loc.PROFILE_EXTRA.APPOINTMENTS]:app_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    And UI: The user creates opportunity appointment with attributes
   """
{ "subject": "<app_name>", "description": "", "activity_type": "Appointment",
  "start_date": "2023-02-27 06:20:15", "end_date": "2024-02-27 07:20:15", "location": null,"users": [], "files": {}}
    """
    When UI: User opens the opportunity update page
    Then User verifies notification "New Appointment [<app_name>] created" <presence>
    Examples:
      | app_name | notification_on | presence      |
      | at_opp   | false           | doesn't exist |
      | at_opp   | true            | exists        |
   @email
  Scenario Outline: User is able to see appointment ownership notification
    Given Clear test mailbox
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.OPPORTUNITIES]:email_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity '<opp_name>' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    And UI: The user changes the opportunity owner to "[prop.altUser]" user
    And UI: The user resets the opportunity owner from "[prop.altUser]" user
    When UI: User opens the opportunity update page
    Then User verifies email notification "You are the new owner of the [<opp_name>] opportunity" with subject "Ownership changed" <presence>
    Examples:
      | opp_name       | notification_on | presence      |
      |  at_opp_[INDEX] | false           | doesn't exist |
      | at_opp_[INDEX] | true            | exists        |

  Scenario Outline: User is able to see opportunity ownership notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.OPPORTUNITIES]:app_notif:<notification_on>"]
    """
    And UI: User uploads an opportunity '<opp_name>' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    And UI: The user changes the opportunity owner to "[prop.altUser]" user
    And UI: The user resets the opportunity owner from "[prop.altUser]" user
    When UI: User opens the opportunity update page
    Then User verifies notification "You are the new owner of the [<opp_name>] opportunity" <presence>
    Examples:
      | opp_name       | notification_on | presence      |
      |  at_opp_[INDEX] | false           | doesn't exist |
      | at_opp_[INDEX] | true            | exists        |