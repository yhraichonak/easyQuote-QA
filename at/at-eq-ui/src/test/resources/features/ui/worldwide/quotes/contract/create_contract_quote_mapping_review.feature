@all @contractquote @ClearTestOpportunityForSuite  @ClearTestWWQuote @ClearTestOpportunity
@ClearTestContact @ClearTestData @ww_quote_mapping_review @ww @localized
Feature: Ability to create worldwide contract quotes - Mapping review

  Background:
    Given Worldwide contract quote is prepared
    And UI: User is logged into system
    And UI: User opens 'Contract Opportunity' quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User changes contract quotes attributes
    """
    { "company":"Europlus Direct", "quote_expiry":"22/20/2022", "quote_currency":"USD - US Dollar","payment_terms":"Credit"}
    """
    And UI: User changes contract quotes supplier 'Orion' attributes
    """
      {"vendors":"Cisco", "country":"US - United States","quote_currency":"USD - US Dollar","distribution_currency":"USD - US Dollar",
        "distributor_file":"distributor_files/ATDistributorFile.xlsx",  "buy_price":"1000","buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"}
    """
    When UI: User selects contract quotes supplier 'Orion' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Orion' contacts 'AT'
    And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
    Then UI: User waits for success notification
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping quote page is loaded
    When UI: User fills contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":null, "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":null, "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
      "Serial Number": {"mappedHeader":"Serial Number", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
    }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping Review quote page is loaded

  Scenario: User is able to modify fields marked as Make editable
    When UI: User fills data table cells
    """
    {"Serial Number":"at_serial_number_[INDEX]"}
    """
    And UI: User selects all items from data table
    And UI: User saves stage '[loc.STAGES_EXTRA.MAPPING_REVIEW]'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.REVIEW.QUOTE_UPDATED]'
    And UI: User refreshes the page
    Then UI: User verifies that asset 'at_sku_0001' exists on data table with attributes
    """
    {"Serial Number":"Input:at_serial_number_[INDEX]"}
    """

  Scenario: User is able to substitute fields values marked with Default value
    Then UI: User verifies that asset 'at_sku_0001' exists on data table with attributes
    """
    {"From Date":"Input:matches:.*(08.01.2021|01.08.2001).*","To Date":"Input:matches:.*(08.31.2022|31.08.2022).*"}
    """

  Scenario: User is able to accept all reviewed assets
    When UI: User fills data table cells
    """
    {"Serial Number":"at_serial_number_[INDEX]"}
    """
    And UI: User selects all items from data table
    And UI: User accepts selected assets
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits for success notification '[loc.WW.CONTRACT.REVIEW.QUOTE_UPDATED]'
    Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is not able to save asset without mandatory fields
    When UI: User fills data table cells
    """
    {"Serial Number":""}
    """
    And UI: User selects all items from data table
    And UI: User accepts selected assets
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits for error notification '[loc.WW.CONTRACT.REVIEW.FIX_ALL]'
    And UI: User verifies that error description '[loc.WW.CONTRACT.REVIEW.VALUE_REQUIRED]' is displayed for supplier 'Orion'

  Scenario: User is able to create multiple groups
    When UI: User fills data table cells
    """
    {"Serial Number":"at_serial_number_[INDEX]"}
    """
    And UI: User creates asset group 'at_group_1' for query 'at_sku_0001'
    And UI: User creates asset group 'at_group_2' for query 'at_sku_0002'
    When UI: User selects all items from data table
    And UI: User saves stage '[loc.WW.CONTRACT.REVIEW.TITLE]'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.REVIEW.QUOTE_UPDATED]'
    When UI: User refreshes the page
    Then UI: User verifies that asset group 'at_group_1' appeared on data table
    And UI: User verifies that asset group 'at_group_2' appeared on data table

  @skip
  Scenario: User is able to generate Serial Number for asset
  @skip
  Scenario: User is able to search asset by text
  @skip
  Scenario: User is able to update row
  @skip
  Scenario: User is able to update all rows
  @skip
  Scenario: User is able to clear asset editable fields
  @skip
  Scenario: User is able to clear asset editable fields


  @skip
  Scenario: User is not able to reject all assets
  @skip
  Scenario: User is able to reject none reviewed assets


