@all @submitted_rescue_quotes @ClearTestOpportunity @ClearTestWWQuote @PrepareRescueQuoteCustomer @localized
Feature: Ability to operate with Submitted Rescue Quotes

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
    When UI: User submit quote with closing date '12/10/2022' and notes 'Custom additional notes'
    Then UI: User waits for success notification '[loc.QUOTE.SUBMIT.SUCCESS]'
    And UI: User waits until Submitted Quotes quote page is loaded

  Scenario: User is able to download submitted quote
    Then UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.DOWNLOAD_QUOTE]' button for the submitted rescue quote in the table
    And UI: User verifies that the submitted rescue quote downloaded

  Scenario: User is able to view submitted quote
    Then UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_QUOTE]' button for the submitted rescue quote in the table
    Then UI: User waits until Preview rescue quote page is loaded

  Scenario: User is able to undo submission of the quote
    Then UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.UNDO]' button for the submitted rescue quote in the table
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits for success notification '[loc.QUOTE.LIST.UNDO_SUBMISSION]'
    And UI: User opens the Drafted Quotes Rescue Quote page
    Then UI: User verifies that the submitted rescue quote is present in the table

  Scenario: User is able to undo submission of the quote
    Then UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.UNDO]' button for the submitted rescue quote in the table
    And UI: User clicks '[loc.COMMON.NO]' button
    Then UI: User verifies that the submitted rescue quote is present in the table

  Scenario: User is able to show submitted quote history
    Then UI: User verifies that the submitted rescue quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.HISTORY]' button for the submitted rescue quote in the table
    And UI: User waits until Quote History quote page is loaded
    And UI: User verifies that the submitted rescue quote history page opened

