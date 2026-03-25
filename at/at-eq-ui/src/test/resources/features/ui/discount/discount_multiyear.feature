@all @discount @ClearTestDiscount @localized
Feature: Multiyear discount operations

  Background:
    Given UI: User is logged into system

  Scenario Outline: User is able to create multiyear discount
    When UI: User creates multiyear discount
    """
    { "name":"<name>", "value":"<value>", "vendor":"<vendor>", "country":"<country>", "duration":"<duration>" }
    """
    Then UI: User waits for success notification '[loc.DISCOUNT.CREATED]'
    And UI: Verify the multiyear discount in the table
    Examples:
      | name               | value | country | vendor | duration              |
      | at_discount[INDEX] | 99    |         |        | 3 [loc.WW.CONTRACT.DISCOUNT.YEAR] |
      | at_discount[INDEX] | 99    | Germany | IBM    | 3 [loc.WW.CONTRACT.DISCOUNT.YEAR] |


  Scenario: User is able to cancel creating multiyear discount
    When UI: User fills in multiyear discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"IBM", "country":"Germany", "duration":"3 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }
    """
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the multiyear discount is absent in the table

  Scenario: User is able to modify multiyear discount
    Given UI: User creates default multiyear discount
    When UI: User opens discount update page
    And UI: User updates discount with '{ "name":"at_discount[INDEX]", "value":"0", "vendor":"Lenovo", "country":"Norway", "duration":"2 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }'
    Then UI: User waits for success notification '[loc.DISCOUNT.UPDATED]'
    And UI: Verify the multiyear discount in the table

  Scenario: User is able to cancel modifying discount
    Given UI: User creates default multiyear discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"at_discount[INDEX]", "value":"0", "vendor":"Lenovo", "country":"Norway", "duration":"2 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }'
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the multiyear discount in the table

  Scenario: User is not able to modify multiyear discount with invalid parameters
    Given UI: User creates default multiyear discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", "value":"$$$" }'
    Then UI: Verify that page contains validation error "[loc.DISCOUNT.MAX_60]"
    And UI: Verify that page contains validation error "[loc.FORM.INVALID_NUMBER]"
    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled

  Scenario: User is able to delete multiyear discount
    Given UI: User creates default multiyear discount
    When UI: User deletes discount
    Then UI: User waits for success notification '[loc.DISCOUNT.DELETED]'
    And UI: Verify the multiyear discount is absent in the table

  Scenario: User is able to activate and deactivate multiyear discount
    Given UI: User creates default multiyear discount
    When UI: User deactivates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.DEACTIVATED]'
    And UI: Verify the multiyear is not active
    When UI: User activates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.ACTIVATED]'
    And UI: Verify the multiyear is active

  Scenario Outline: User is not able to create invalid multiyear discount
    When UI: User fills in multiyear discount form
    """
    { "name":"<invalidName>", "value":"<invalidValue>" }
    """
    Then UI: Verify that page contains validation error "<errorMessage>"
    And UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    Examples:
      | invalidName                                                   | invalidValue | errorMessage                                     |
      |                                                               |              | [loc.FORM.NAME], [loc.FORM.PERCENTAGE]           |
      | 1111111111111111111111111111111111111111111111111111111111111 | -1           | [loc.DISCOUNT.MAX_60], [loc.FORM.PERCENTAGE_MIN] |
      | iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii | 101          | [loc.DISCOUNT.MAX_60], [loc.FORM.PERCENTAGE_MAX] |
      |                                                               | www          | [loc.FORM.NAME], [loc.FORM.INVALID_NUMBER]       |

  Scenario: User is able to view multiyear discount
    Given UI: User creates default multiyear discount
    When UI: User opens discount view page
    And UI: Verify discount on view page
    """
    {  "[loc.DISCOUNT.NAME]":"at_discount[INDEX]",  "[loc.DISCOUNT.DISCOUNT]":"99", "[loc.DISCOUNT.VENDOR]":"Cisco", "[loc.DISCOUNT.COUNTRY]":"United Kingdom", "[loc.DISCOUNT.DURATION]":"3" }
    """

  Scenario Outline: User is able to use discount search bar
    Given UI: User creates default multiyear discount
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
      | input       | result                     |
      | 101         | [loc.COMMON.NO_DATA_FOUND] |
      | 99          | 99                         |
      | at_discount | at_discount                |

  Scenario: User is not able to create identical multiyear discount
    Given UI: User creates default multiyear discount
    When UI: User fills in multiyear discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"Cisco", "country":"United Kingdom", "duration":"3 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.DISCOUNT_EXTRA.ALREADY_EXISTS]'

  Scenario Outline: User is able so sort the multiyear discount table
    Given UI: User creates multiyear discount
    """
    { "name":"at_discount111", "value":"88", "vendor":"Cisco", "country":"Italy", "duration":"2 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }
    """
    And UI: User creates multiyear discount
    """
    { "name":"at_discount222", "value":"7", "vendor":"Dell", "country":"Mexico", "duration":"5 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }
    """
    And UI: User creates multiyear discount
    """
    { "name":"at_discount333", "value":"12", "vendor":"IBM", "country":"Portugal", "duration":"4 [loc.WW.CONTRACT.DISCOUNT.YEAR]" }
    """
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order> order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order2> order
    Examples:
      | column                    | order      | order2    |
      | [loc.DISCOUNT.TITLE]   | ascending | descending |
      | [loc.DISCOUNT.DURATION]   | ascending | descending |
      | [loc.DISCOUNT.PERCENTAGE] | ascending | descending |
      | [loc.DISCOUNT.COUNTRY]    | ascending | descending |
      | [loc.DISCOUNT.VENDOR]     | ascending | descending |
    