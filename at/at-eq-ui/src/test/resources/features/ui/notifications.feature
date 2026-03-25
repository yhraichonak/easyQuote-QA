@all @notification @ReadAllNotifications @localized
Feature: Assets operations

  Scenario Outline: User is able to track Data Sync notification
    Given  UI: User is logged into system
    And  UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.SYNCHRONIZATION]:app_notif:<notification_on>"]
    """
    And UI: The user syncs the company "AT Company [INDEX]" data
    And UI: User refreshes the page
    Then User verifies notification "matches:.*Data sync of Company.*AT Company.*has been failed.*" <presence>
    Examples:
       | notification_on | presence      |
       | false           | doesn't exist |
       | false           | doesn't exist |
       | true            | exists        |


  Scenario: User is able to change password
    Given  UI: User "[prop.alt2User]" is logged into system with password "[prop.defaultUserPassword]" or "[prop.altUserPassword]"
    And UI: User opens Profile page
    And UI: User changes password
    And UI: User refreshes the page
    Then User verifies notification "You have successfully changed your password" exists


  Scenario: User is able to mark all notification as read
    Given  UI: User is logged into system
    And UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.SYNCHRONIZATION]:app_notif:true"]
    """
    And UI: The user syncs the company "AT Company [INDEX]" data
    And UI: User refreshes the page
    And User opens all notifications page
    And User marks all notifications as read
    And UI: User waits for success notification '[loc.NOTIFICATION.READ_ALL_]'
    And User verifies that unread notifications list is empty

  Scenario: User is able to delete all notifications
    Given  UI: User is logged into system
    And UI: User opens Profile page
    And UI: User sets  notification settings
    """
    ["[loc.PROFILE_EXTRA.SYNCHRONIZATION]:app_notif:true"]
    """
    And UI: The user syncs the company "AT Company [INDEX]" data
    And UI: User refreshes the page
    And User opens all notifications page
    And User deletes all notifications
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits for success notification '[loc.NOTIFICATION.DELETED_ALL]'
    And User verifies that notifications list is empty