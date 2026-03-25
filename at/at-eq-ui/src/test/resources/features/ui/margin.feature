@all @margin @ClearTestMargin @localized
Feature: Margins operations

  Background:
    Given UI: User is logged into system

  Scenario Outline: User is able to create margin
    When UI: User creates margin
    """
    { "value":"<value>", "quote_type":"<quoteType>", "country":"<country>", "vendor":"<vendor>" }
    """
    Then UI: User waits for success notification '[loc.MARGIN.CREATED]'
    Then UI: Verify the margin in the table
    Examples:
      | value | quoteType | country     | vendor                     |
      | 99    |           |             |                            |
      | 99    | Renewal   | Netherlands | Hewlett Packard Enterprise |

  Scenario: User is able to cancel creating margin
    When UI: User fills in margin form
    """
    {
      "value": "99",
      "quote_type":"New",
      "country":"Netherlands",
      "vendor": "Hewlett Packard Enterprise"
    }
    """
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the margin is absent in the table

  @ClearTestMarginByText
  Scenario: User is able to modify margin
    Given UI: User creates default margin
    When UI: User opens margin update page
    And UI: User updates margin with '{"value":"77", "quote_type":"Renewal", "country":"Canada", "vendor":"Dell"}'
    Then UI: User waits for success notification '[loc.MARGIN.UPDATED]'
    Then UI: Verify the margin in the table

  Scenario: User is able to cancel modifying margin
    Given UI: User creates default margin
    When UI: User opens margin update page
    And UI: User updates margin form with '{"value":"0", "country":"Canada", "vendor": "Dell"}'
    And UI: User clicks '[loc.COMMON.BACK]' button
    Then UI: Verify the margin in the table

  Scenario: User is not able to modify margin with invalid parameters
    Given UI: User creates default margin
    When UI: User opens margin update page
    And UI: User updates margin form with '{ "value":"$$$" }'
    And UI: Verify that page contains validation error "[loc.COMMON.VALID_PHONE]"
    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled

  Scenario: User is able to activate and deactivate margin
    Given UI: User creates default margin
    When UI: User deactivates item with '99'
    Then UI: User waits for success notification '[loc.MARGIN.DEACTIVATED]'
    And UI: Verify the margin is not active
    When UI: User activates item with '99'
    Then UI: User waits for success notification '[loc.MARGIN.DEACTIVATED]'
    And UI: Verify the margin is active

  Scenario: User is able to delete margin
    Given UI: User creates default margin
    When UI: User deletes margin
    Then UI: User waits for success notification '[loc.MARGIN.DELETED]'
    Then UI: Verify the margin is absent in the table

  Scenario Outline: User is not able to create invalid margin
    When UI: User fills in margin form
    """
    { "value":"<invalidValue>" }
    """
    Then UI: Verify that page contains validation error "<message>"
    And UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    Examples:
      | invalidValue | message                   |
      |              | [loc.FORM.PERCENTAGE]     |
      | -1           | [loc.FORM.PERCENTAGE_MIN] |
      | 101          | [loc.FORM.PERCENTAGE_MAX] |
      | www          | [loc.FORM.INVALID_NUMBER] |

  Scenario: User is able to view margin
    Given UI: User creates default margin
    When UI: User views the margin
    Then UI: Verify margin on view page
     """
     { "[loc.MARGIN.MARGIN]":"99", "[loc.MARGIN.TYPE]":"New", "[loc.MARGIN.COUNTRY]":"United Kingdom", "[loc.MARGIN.VENDOR]": "Cisco" }
     """

  Scenario: User is able to view margin in new page
    Given UI: User creates default margin
    When UI: User views the margin in new page
    Then UI: Verify margin on view page
     """
     { "[loc.MARGIN.MARGIN]":"99", "[loc.MARGIN.TYPE]":"New", "[loc.MARGIN.COUNTRY]":"United Kingdom", "[loc.MARGIN.VENDOR]": "Cisco" }
     """
    And UI: User closes the new page

  Scenario Outline: User is able to use search bar
    Given UI: User creates default margin
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
      | input | result                     |
      | 101   | [loc.COMMON.NO_DATA_FOUND] |
      | 99    | 99                         |

  Scenario: User is not able to create identical margin
    Given UI: User creates default margin
    When UI: User fills in margin form
    """
    { "value":"99", "quote_type":"New", "country":"United Kingdom", "vendor": "Cisco" }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.MARGIN_EXTRA.ALREADY_EXISTS]'

  Scenario Outline: User is able so sort the margin table
    Given UI: User creates margin
    """
    {
      "value": "99",
      "country":"United States",
      "vendor": "Dell"
    }
    """
    And UI: User creates margin
    """
    {
      "value": "16",
      "country":"Netherlands",
      "vendor": "Hewlett Packard Enterprise"
    }
    """
    And UI: User creates margin
    """
    {
      "value": "4",
      "country":"United Kingdom",
      "vendor": "IBM"
    }
    """
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order1> order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in <order2> order
    Examples:
      | column               | order1     | order2    |
      | [loc.MARGIN.MARGIN]  | ascending  | descending |
      | [loc.MARGIN.VENDOR]  | ascending | descending |
      | [loc.MARGIN.TYPE]    | ascending | descending |
      | [loc.MARGIN.COUNTRY] | ascending | descending |
     