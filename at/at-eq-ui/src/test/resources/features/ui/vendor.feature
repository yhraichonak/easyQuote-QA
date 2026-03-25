@all @asset @ClearTestVendor @localized
Feature: Vendor operations

  Scenario Outline: User is able to create vendor
    Given UI: User is logged into system
    When UI: User creates vendor 'as usual'
    """
    {"name":"<name>", "short_code":"<short_code>", "countries":<countries>}
    """
    Then UI: User waits for success notification '[loc.VENDOR.CREATED]'
    And UI: User verifies that item 'at_vendor' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor","[loc.VENDOR.SHORT_CODE]":"V_"}
    """
    Examples:
    | name              | short_code | countries                       |
    | at_vendor[UNIQUE] | V_[UNIQUE] | ["France", "Canada", "Andorra"] |

  Scenario: User is able to create vendor for all countries
    Given UI: User is logged into system
    When UI: User creates vendor 'with all countries'
    """
    {"name":"at_vendor[UNIQUE]","short_code":"V_[UNIQUE]"}
    """
    Then UI: User waits for success notification '[loc.VENDOR.CREATED]'
    And UI: User verifies that item 'at_vendor' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor","[loc.VENDOR.SHORT_CODE]":"V_"}
    """
    
  Scenario: User is able to create vendor with an image
    Given UI: User is logged into system
    When UI: User creates vendor 'with an image'
    """
    { "name":"at_vendor[UNIQUE]", "short_code":"V_[UNIQUE]","countries":["United Kingdom"]}
    """
    Then UI: User waits for success notification '[loc.VENDOR.CREATED]'
    And UI: User verifies that item 'at_vendor' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor","[loc.VENDOR.SHORT_CODE]":"V_"}
    """
    And UI: Verify the vendor logo appears in the data table

  Scenario Outline: User is not able to create vendor with invalid details
    Given UI: User is logged into system
    When UI: User fills vendor details
    """
    {"name":"<name>","short_code":"<short_code>","countries":<countries>}
    """
    Then UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    And UI: Verify that page contains validation error "<validation_message>"
    Examples:
      | name   | short_code | countries          | validation_message    |
      |        | CODE       | ["United Kingdom"] | [loc.FORM.NAME]       |
      | vendor |            | ["United Kingdom"] | [loc.FORM.SHORT_CODE] |
      | vendor | CODE       | []                 | [loc.FORM.COUNTRY]    |

  Scenario Outline: User is not able to create duplicate vendor
    Given UI: User is logged into system
    And UI: User creates vendor 'as usual'
    """
    {"name":"at_vendor111", "short_code":"V_111","countries":["United Kingdom"]}
    """
    When UI: User fills vendor details
    """
    {"name":"<name>","short_code":"<short_code>","countries":["United Kingdom"]}
    """
    And UI: User clicks '[loc.COMMON.SAVE]' button
    Then UI: User waits for error notification '<error_notification>'
    Examples:
      | name              | short_code | error_notification             |
      | at_vendor111      | V_[UNIQUE] | [loc.VENDOR_EXTRA.NAME_EXISTS] |
      | at_vendor[UNIQUE] | V_111      | [loc.VENDOR_EXTRA.ISO_TAKEN]  |

  Scenario: User is able to modify vendor
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User updates the vendor 'as usual'
    """
    {"name":"at_vendor_updated","short_code":"V_UPDATED","countries":["United Kingdom", "Belgium"]}
    """
    Then UI: User verifies that item 'at_vendor_updated' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor_updated","[loc.VENDOR.SHORT_CODE]":"V_UPDATED"}
    """

  Scenario: User is able to modify vendor by selecting all countries
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User updates the vendor 'with all countries'
    """
    """
    Then UI: User verifies that item 'at_vendor' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor","[loc.VENDOR.SHORT_CODE]":"V_"}
    """

  Scenario: User is able to modify vendor by uploading an image
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User updates the vendor 'with an image'
    """
    """
    Then UI: User verifies that item 'at_vendor' exists on data table with attributes
    """
    {"[loc.VENDOR.NAME]":"at_vendor", "[loc.VENDOR.SHORT_CODE]":"V_"}
    """
    And UI: Verify the vendor logo appears in the data table

  Scenario: User is able to change vendor image
    Given UI: User is logged into system
    And UI: User creates vendor 'with an image'
    """
    { "name":"at_vendor[UNIQUE]", "short_code":"V_[UNIQUE]","countries":["United Kingdom"]}
    """
    And Save the vendor image as 'image1'
    When UI: User updates the vendor 'with an image'
    """
    """
    And Save the vendor image as 'image2'
    Then UI: Verify that files 'image1' and 'image2' are different

  Scenario Outline: User is not able to modify vendor with invalid details
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User updates the vendor form
    """
    {"name":"<name>","short_code":"<short_code>","countries":<countries>}
    """
    Then UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
    And UI: Verify that page contains validation error "<validation_message>"
    Examples:
    | name   | short_code | countries          | validation_message        |
    | aa     | CODE       | ["United Kingdom"] | [loc.FORM.NAME]                |
    | vendor | a          | ["United Kingdom"] | [loc.FORM.SHORT_CODE]          |

  Scenario: User is able to activate and deactivate vendor
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User deactivates item with 'at_vendor'
    Then UI: User waits for success notification '[loc.VENDOR.DEACTIVATED]'
    And UI: Verify the vendor is not active
    And UI: User activates item with 'at_vendor'
    Then UI: User waits for success notification '[loc.VENDOR.ACTIVATED]'
    And UI: Verify the vendor is active

  Scenario: User is able to view vendor
    Given UI: User is logged into system
    When UI: User creates vendor 'with all countries, with an image'
    """
    {"name":"at_vendor[UNIQUE]","short_code":"V_[UNIQUE]"}
    """
    When UI: User views vendor
    Then UI: Verify vendor on view page

  Scenario: User is able to veiw vendor in new page
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User views vendor in new page
    Then UI: Verify vendor on view page
    And UI: User closes the new page

  Scenario Outline: User is able to search in vendor table
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
    | input       | result        |
    | $$$         | [loc.COMMON.NO_DATA_FOUND] |
    | at_vendor   | at_vendor     |
    | v_          | v_            |


  Scenario Outline: User is able to sort vendor table
    Given UI: User is logged into system
    And UI: User creates default vendor
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in ascending order
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in descending order
    Examples:
      | column                  |
      | [loc.VENDOR.NAME]       |
      | [loc.VENDOR.SHORT_CODE] |

  Scenario: User is able to delete vendor
    Given UI: User is logged into system
    And UI: User creates default vendor
    And UI: User verifies that item 'at_vendor' is present in data table
    When UI: User deletes item 'at_vendor'
    Then UI: User waits for success notification '[loc.VENDOR.DELETED]'
    And UI: User verifies that item 'at_vendor' isn't present in data table
    