@all @PrepareRescueQuoteCustomer @rescue_quote_import @localized
Feature: Ability to create rescue quotes - Quote Import Step

  @severity=critical
  Scenario: User is able import rescue quote
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded

  Scenario: User is able import rescue quote - change quote currency
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User sets Total Buy Price to "1100" for the rescue quote
    And UI: User sets Vendor to "Cisco" for the rescue quote
    And UI: User sets Country to "United Kingdom" for the rescue quote
    And UI: User changes quote currency to "USD - US Dollar"
    And UI: User changes default currency to "USD - US Dollar"
    And UI: User saves stage '[loc.QUOTE.GO.IMPORT]'
    And UI: User refreshes the page
    And UI: User verifies rescue quote attributes
    """
    {
    "Country":"matches:.*United Kingdom.*",
    "Vendor":"matches:.*Cisco.*",
    "Total Buy price":"matches:.*1100.*",
    "Target Currency":"matches:.*USD - US Dollar.*",
    "Default Currency":"matches:.*USD - US Dollar.*",
    "Total Buy price":"matches:.*1100.*"
    }
  """