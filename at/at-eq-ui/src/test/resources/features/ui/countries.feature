@all @country @ClearTestCountry @localized
Feature: Country operations

  Scenario: User is able to create country
    Given UI: User is logged into system
    When UI: User creates country
    """
    {
      "name":"at_country[INDEX]",
      "iso_3166_2":"Q1",
      "default_currency":"US Dollar - $",
      "currency_code":"atc",
      "currency_name":"at_currency[INDEX]",
      "currency_symbol":"$$$"
    }
    """
    Then UI: User waits for success notification '[loc.COUNTRY.CREATED]'
    And UI: User verifies that item 'at_country' exists on data table with attributes
    """
    {
      "[loc.COUNTRY.NAME]":"at_country",
      "[loc.COUNTRY.ISO_CODE]":"Q1",
      "[loc.COUNTRY.CURRENCY]":"at_currency",
      "[loc.COUNTRY.CODE]":"atc",
      "[loc.COUNTRY.SYMBOL]":"$$$"
    }
    """

  Scenario Outline: User is not able to create country with invalid details
    Given UI: User is logged into system
    When UI: User fills country details
    """
    {
      "name":"<name>",
      "iso_3166_2":"<iso>",
      "default_currency":"<default_currency>",
      "currency_code":"<currency_code>",
      "currency_name":"<currency_name>",
      "currency_symbol":"<currency_symbol>"
    }
    """
    Then UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    And UI: Verify that page contains validation error "<validation_message>"
    Examples:
      | name | iso | default_currency | currency_code | currency_name | currency_symbol | validation_message                 |
      |      | BB  | US Dollar - $    | CC            | DD            | EE              | [loc.FORM.NAME]                    |
      | AA   |     | US Dollar - $    | CC            | DD            | EE              | [loc.COUNTRY.ISO_CODE_REQ]         |
      | AA   | BBB | US Dollar - $    | CC            | DD            | EE              | [loc.COUNTRY.LENGTH_2]             |
      | AA   | BB  |                  | CC            | DD            | EE              | [loc.COUNTRY.DEFAULT_CURRENCY_REQ] |

  Scenario: User is not able to create country with the same ISO code
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User fills country details
    """
    {
      "name":"AA",
      "iso_3166_2":"Q0",
      "default_currency":"US Dollar - $",
      "currency_code":"CC",
      "currency_name":"DD",
      "currency_symbol":"EE"
    }
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '[loc.COUNTRY_EXTRA.ISO_EXISTS]'

  Scenario: User is able to update country
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User updates the country
    """
    {
      "name":"at_country_update",
      "iso_3166_2":"Q2",
      "default_currency":"Australian Dollar - AU$",
      "currency_code":"CCC",
      "currency_name":"DD",
      "currency_symbol":"EE"
    }
    """
    Then UI: User waits for success notification '[loc.COUNTRY.UPDATED]'
    And UI: User verifies that item 'at_country' exists on data table with attributes
    """
    {
      "[loc.COUNTRY.NAME]":"at_country_update",
      "[loc.COUNTRY.ISO_CODE]":"Q2",
      "[loc.COUNTRY.CURRENCY]":"DD",
      "[loc.COUNTRY.CODE]":"CC",
      "[loc.COUNTRY.SYMBOL]":"EE"
    }
    """

  Scenario Outline: User is not able to update country with invalid details
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User updates the country form
    """
    { "<field>":"<value>" }
    """
    Then UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
    And UI: Verify that page contains validation error "<validation_message>"
    Examples:
      | field           | value | validation_message                |
      | currency_code   |       | [loc.COUNTRY.CURRENCY_CODE_REQ]   |
      | currency_name   |       | [loc.COUNTRY.CURRENCY_NAME_REQ]   |
      | currency_symbol |       | [loc.COUNTRY.CURRENCY_SYMBOL_REQ] |

  Scenario: User is able to delete country
    Given UI: User is logged into system
    And UI: User creates default country
    And UI: User verifies that item 'at_country' is present in data table
    When UI: User deletes item 'at_country'
    Then UI: User waits for success notification '[loc.COUNTRY.DELETED]'
    And UI: User verifies that item 'at_country' isn't present in data table

  Scenario: User is able to deativate and activate country
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User deactivates item with 'at_country'
    Then UI: User waits for success notification '[loc.COUNTRY.DEACTIVATED]'
    And UI: Verify the country is not active
    When UI: Show '500' records in table
    And UI: User activates item with 'at_country'
    Then UI: User waits for success notification '[loc.COUNTRY.ACTIVATED]'
    And UI: Verify the country is active

  Scenario: User is able to view country
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User views the country
    Then UI: Verify the country on the view page

  Scenario: User is able to view country in new page
    Given UI: User is logged into system
    And UI: User creates default country
    When UI: User views the country in new page
    Then UI: Verify the country on the view page
    And UI: User closes the new page

  Scenario Outline: User is able to search in the country table
    Given UI: User is logged into system
    When UI: User opens country list page
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
      | input         | result                     |
      | $$$           | [loc.COMMON.NO_DATA_FOUND] |
      | united states | united states              |
      | gb            | gb                         |
      | euro          | euro                       |
      | usd           | usd                        |

  Scenario Outline: User is able to sort the country table
    Given UI: User is logged into system
    When UI: User opens country list page
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in descending order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in ascending order
    Examples:
      | column |
      | [loc.COUNTRY.NAME]   |
    