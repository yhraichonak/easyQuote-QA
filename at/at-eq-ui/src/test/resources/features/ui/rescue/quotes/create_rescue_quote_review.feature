@all @PrepareRescueQuoteCustomer @rescue_quote_review @localized
Feature: Ability to create rescue quotes - Quote Review Step

  Background:
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded
    When UI: User fills rescue quotes mapping attributes
    """
    { "Service Level Description": {"mappedHeader":"Support Package Description"},
      "Quantity": { "mappedHeader":null,"defaultValue": "true" }}
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Review rescue quote page is loaded

  Scenario: User is able to accept all reviewed items
    When UI: User selects all items from data table
    And UI: User accepts selected assets
    And UI: User waits for success notification '[loc.QUOTE.REVIEW.SELECTED]'
    Then UI: User waits until Margins rescue quote page is loaded

  Scenario: User is able to reject reviewed items
    And UI: User rejects selected assets
    And UI: User waits for success notification '[loc.QUOTE.REVIEW.REJECTED]'
    Then UI: User waits until Margins rescue quote page is loaded

  Scenario: User is not able to reject all assets
    And UI: User selects all items from data table
    And UI: User rejects selected assets
    And UI: User waits for error notification panel '[loc.QUOTE.REVIEW.FAILED_ALL]'

  Scenario: User is able to substitute fields values marked with Default value
    Then UI: User verifies that asset 'HP DL380p Gen8 E5-2640 Base EU Svr' exists on data table with attributes
    """
    {"Quantity":"1"}
    """