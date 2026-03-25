@all @discount @ClearTestDiscount @localized
Feature: Promotion discount operations

  Background:
    Given UI: User is logged into system

  Scenario Outline: User is able to create promotion discount
    When UI: User creates promotion discount
    """
    { "name":"<name>", "value":"<value>", "vendor":"<vendor>", "country":"<country>", "minimum_limit":"<minimum_limit>" }
    """
    Then UI: User waits for success notification '[loc.DISCOUNT.CREATED]'
    And UI: Verify the promotion discount in the table
    Examples:
      | name               | value | country | vendor | minimum_limit |
      | at_discount[INDEX] | 99    |         |        | 0             |
      | at_discount[INDEX] | 99    | Germany | IBM    | 1000          |

  Scenario: User is able to cancel creating promotion discount
    When UI: User fills in promotion discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"IBM", "country":"Germany", "minimum_limit":"1" }
    """
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the promotion discount is absent in the table

  Scenario: User is able to modify promotion discount
    Given UI: User creates default promotion discount
    When UI: User opens discount update page
    And UI: User updates discount with '{ "name":"at_discount[INDEX]", "value":"0", "vendor":"Lenovo", "country":"Norway", "minimum_limit":"0" }'
    Then UI: User waits for success notification '[loc.DISCOUNT.UPDATED]'
    And UI: Verify the promotion discount in the table

  Scenario: User is able to cancel modifying discount
    Given UI: User creates default promotion discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"at_discount[INDEX]", "value":"0", "vendor":"Lenovo", "country":"Norway", "minimum_limit":"0" }'
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the promotion discount in the table

  Scenario: User is not able to modify promotion discount with invalid parameters
    Given UI: User creates default promotion discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", "value":"$$$" }'
    Then UI: Verify that page contains validation error "[loc.DISCOUNT.MAX_60]"
    And UI: Verify that page contains validation error "[loc.FORM.INVALID_NUMBER]"
    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled

  Scenario: User is not able to modify promotion discount with negative limit
    Given UI: User creates default promotion discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "minimum_limit":"-10" }'
    And UI: User clicks '[loc.COMMON.UPDATE]' button
    Then UI: User waits for error notification '[loc.DISCOUNT_EXTRA.MIN_LIMIT]'

  Scenario: User is able to delete promotion discount
    Given UI: User creates default promotion discount
    When UI: User deletes discount
    Then UI: User waits for success notification '[loc.DISCOUNT.DELETED]'
    And UI: Verify the promotion discount is absent in the table

  Scenario: User is able to activate and deactivate promotion discount
    Given UI: User creates default promotion discount
    When UI: User deactivates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.DEACTIVATED]'
    And UI: Verify the promotion is not active
    When UI: User activates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.ACTIVATED]'
    And UI: Verify the promotion is active

  Scenario Outline: User is not able to create invalid promotion discount
    When UI: User fills in promotion discount form
    """
    { "name":"<invalidName>", "value":"<invalidValue>", "minimum_limit":"<invalidLimit>" }
    """
    Then UI: Verify that page contains validation error "<errorMessage>"
    And UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    Examples:
      | invalidName                                                   | invalidValue | invalidLimit | errorMessage                                                                |
      |                                                               |              |              | [loc.FORM.NAME], [loc.FORM.PERCENTAGE], [loc.DISCOUNT.LIMIT_REQ]            |
      | 1111111111111111111111111111111111111111111111111111111111111 | -1           | www          | [loc.DISCOUNT.MAX_60], [loc.FORM.PERCENTAGE_MIN], [loc.FORM.INVALID_NUMBER] |
      | iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii | 101          | $            | [loc.DISCOUNT.MAX_60], [loc.FORM.PERCENTAGE_MAX], [loc.FORM.INVALID_NUMBER] |
      |                                                               | www          |              | [loc.FORM.NAME], [loc.FORM.INVALID_NUMBER], [loc.DISCOUNT.LIMIT_REQ]        |

  Scenario: User is not able to save promotion discount with negative limit
    When UI: User fills in promotion discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "minimum_limit":"-1" }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.DISCOUNT_EXTRA.MIN_LIMIT]'

  Scenario: User is able to view promotion discount
    Given UI: User creates default promotion discount
    When UI: User opens discount view page
    And UI: Verify discount on view page
    """
    { "[loc.DISCOUNT.TITLE]":"at_discount[INDEX]", "[loc.DISCOUNT.DISCOUNT]":"99", "[loc.DISCOUNT.VENDOR]":"Cisco", "[loc.DISCOUNT.COUNTRY]":"United Kingdom", "[loc.DISCOUNT.LIMIT]  ":"99999" }
    """

  Scenario Outline: User is able to use discount search bar
    Given UI: User creates default promotion discount
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
      | input       | result                     |
      | 101         | [loc.COMMON.NO_DATA_FOUND] |
      | 99          | 99                         |
      | at_discount | at_discount                |

  Scenario: User is not able to create identical promotion discount
    Given UI: User creates default promotion discount
    When UI: User fills in promotion discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"Cisco", "country":"United Kingdom", "minimum_limit":"99999" }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.DISCOUNT_EXTRA.ALREADY_EXISTS]'

  Scenario Outline: User is able so sort the promotion discount table
    Given UI: User creates promotion discount
    """
    { "name":"at_discount111", "value":"66", "vendor":"Cisco", "country":"United Kingdom", "minimum_limit":"77777" }
    """
    And UI: User creates promotion discount
    """
    { "name":"at_discount222", "value":"18", "vendor":"Dell", "country":"France", "minimum_limit":"100000" }
    """
    And UI: User creates promotion discount
    """
    { "name":"at_discount333", "value":"3", "vendor":"IBM", "country":"United States", "minimum_limit":"300" }
    """
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order> order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order2> order
    Examples:
      | column                    | order      | order2    |
      | [loc.DISCOUNT.TITLE]      | ascending | descending |
      | [loc.DISCOUNT.PERCENTAGE] | ascending | descending |
      | [loc.DISCOUNT.LIMIT]      | ascending | descending |
      | [loc.DISCOUNT.COUNTRY]    | ascending | descending |
      | [loc.DISCOUNT.VENDOR]     | ascending | descending |
