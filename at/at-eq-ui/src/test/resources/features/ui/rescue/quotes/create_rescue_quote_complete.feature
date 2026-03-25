@all @PrepareRescueQuoteCustomer @rescue_quote_complete @localized
Feature: Ability to create rescue quotes - Quote Complete Step

  Background:
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 30 seconds timeout
    And UI: User sets Total Buy Price to "1100" for the rescue quote
    And UI: User sets Vendor to "Cisco" for the rescue quote
    And UI: User sets Country to "United Kingdom" for the rescue quote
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
    And UI: User clicks '[loc.QUOTE.MARGIN.SKIP]' button
    Then UI: User waits until Discounts rescue quote page is loaded
    And UI: User clicks '[loc.QUOTE.DISCOUNT.SKIP]' button
    Then UI: User waits until Additional Details rescue quote page is loaded
    And UI: User set pricing document to '[UNIQUE]' for the rescue quote
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Preview rescue quote page is loaded
    And UI: User remembers rescue quote number
    And UI: User clicks '[loc.COMMON.SUBMIT]' button
    Then UI: User waits until Complete rescue quote page is loaded

  Scenario: User is able to submit rescue quote with custom closing date and notes
    When UI: User submit quote with closing date '12/10/2022' and notes 'Custom additional notes'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.SUBMIT.SUBMIT_SUCCESS]'
    And UI: User waits until Submitted Quotes quote page is loaded
    Then UI: User verifies that the submitted rescue quote is present in the table