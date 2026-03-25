@all @discount @ClearTestDiscount @localized
Feature: SND discount operations

  Background:
    Given UI: User is logged into system

  Scenario Outline: User is able to create snd discount
    When UI: User creates snd discount
    """
    { "name":"<name>", "value":"<value>", "vendor":"<vendor>", "country":"<country>" }
    """
    Then UI: User waits for success notification '[loc.DISCOUNT.CREATED]'
    And UI: Verify the snd discount in the table
    Examples:
      | name               | value | country | vendor |
      | at_discount[INDEX] | 99    |         |        |
      | at_discount[INDEX] | 99    | Germany | IBM    |

  Scenario: User is able to cancel creating snd discount
    When UI: User fills in snd discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"IBM", "country":"Germany" }
    """
    Then UI: Verify that button '[loc.COMMON.SAVE]' is enabled
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the snd discount is absent in the table

  Scenario: User is able to modify snd discount
    Given UI: User creates default snd discount
    When UI: User opens discount update page
    And UI: User updates discount with '{ "name":"at_discount[INDEX]", "value":"77", "vendor":"Lenovo", "country":"Norway" }'
    Then UI: User waits for success notification '[loc.DISCOUNT.UPDATED]'
    And UI: Verify the snd discount in the table

  Scenario: User is able to cancel modifying discount
    Given UI: User creates default snd discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"at_snd", "value":"77", "vendor":"Lenovo", "country":"Norway" }'
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the snd discount in the table

  Scenario: User is not able to modify snd discount with invalid parameters
    Given UI: User creates default snd discount
    When UI: User opens discount update page
    And UI: User updates discount form with '{ "name":"iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", "value":"$$$" }'
    Then UI: Verify that page contains validation error "[loc.DISCOUNT.MAX_60]"
    And UI: Verify that page contains validation error "[loc.FORM.INVALID_NUMBER]"
    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled

  Scenario: User is able to delete snd discount
    Given UI: User creates default snd discount
    When UI: User deletes discount
    Then UI: User waits for success notification '[loc.DISCOUNT.DELETED]'
    And UI: Verify the snd discount is absent in the table

  Scenario: User is able to activate and deactivate snd discount
    Given UI: User creates default snd discount
    When UI: User deactivates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.DEACTIVATED]'
    And UI: Verify the snd is not active
    When UI: User activates item with 'at_discount[INDEX]'
    Then UI: User waits for success notification '[loc.COMMON_EXTRA.ACTIVATED]'
    And UI: Verify the snd is active

  Scenario Outline: User is not able to create invalid snd discount
    When UI: User fills in snd discount form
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

  Scenario: User is able to view snd discount
    Given UI: User creates default snd discount
    When UI: User opens discount view page
    And UI: Verify discount on view page
    """
    { "[loc.DISCOUNT.NAME]":"at_discount[INDEX]", "[loc.DISCOUNT.DISCOUNT]":"99", "[loc.DISCOUNT.VENDOR]":"Cisco", "[loc.DISCOUNT.COUNTRY]":"United Kingdom" }
    """

  Scenario Outline: User is able to use discount search bar
    Given UI: User creates default snd discount
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
      | input       | result                     |
      | 101         | [loc.COMMON.NO_DATA_FOUND] |
      | 99          | 99                         |
      | at_discount | at_discount                |

  Scenario: User is not able to create identical snd discount
    Given UI: User creates default snd discount
    When UI: User fills in snd discount form
    """
    { "name":"at_discount[INDEX]", "value":"99", "vendor":"Cisco", "country":"United Kingdom" }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.DISCOUNT_EXTRA.ALREADY_EXISTS]'


  Scenario Outline: User is able so sort the snd discount table
    Given UI: User creates snd discount
    """
    { "name":"at_discount111", "value":"99", "vendor":"Cisco", "country":"France" }
    """
    And UI: User creates snd discount
    """
    { "name":"at_discount333", "value":"15", "vendor":"Hewlett Packard Enterprise", "country":"United Kingdom" }
    """
    And UI: User creates snd discount
    """
    { "name":"at_discount222", "value":"4", "vendor":"Lenovo", "country":"United States" }
    """
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order> order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order2> order
    Examples:
      | column                    | order      | order2     |
      | [loc.DISCOUNT.DISCOUNT]   | ascending | descending  |
      | [loc.DISCOUNT.PERCENTAGE] | ascending  | descending |
      | [loc.DISCOUNT.COUNTRY]    | ascending | descending  |
      | [loc.DISCOUNT.VENDOR]     | ascending | descending  |