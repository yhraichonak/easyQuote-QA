@all @login
Feature: User authentication and authorization

  @severity=critical
  Scenario: User is able to login into system with valid credentials
    When UI: User tries to login into system with default username and password "[prop.defaultUserPassword]"
    Then UI: Verify that user is logged in
