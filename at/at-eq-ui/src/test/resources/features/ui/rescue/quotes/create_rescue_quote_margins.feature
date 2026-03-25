@all @PrepareRescueQuoteCustomer @rescue_quote_margin @localized
Feature: Ability to create rescue quotes - Quote Margins Step

  Background:
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User sets Total Buy Price to "1100" for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded
    When UI: User fills rescue quotes mapping attributes
    """
    { "Service Level Description": {"mappedHeader":"Support Package Description"}}
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Review rescue quote page is loaded
    And UI: User rejects selected assets
    Then UI: User waits until Margins rescue quote page is loaded

  @severity=critical
  Scenario Outline: User is able to apply margin to rescue quote
    When UI: User applies rescue quote margin '<margin>'
    And UI: User clicks '[loc.QUOTE.MARGIN.APPLY_MARGIN]' button
    And UI: User waits for success notification '[loc.QUOTE.MARGIN.APPLIED]'
    Then UI: User waits until Discounts rescue quote page is loaded
    Then UI: User verifies the remaining discount is '<discount>'
    Examples:
      | margin | discount |
      | 20     | 94.87    |
