@all @PrepareRescueQuoteCustomer @rescue_quote_preview @localized
Feature: Ability to create rescue quotes - Quote Preview Step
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

  Scenario: User is able to review rescue quote preview First Page
     Then  UI: User verifies page form labeled values
     """
     {
        "Quotation Number:":"SWH-EQ-",
        "Quotation Valid Until:":"01/01/2025",
        "Support Start Date:":"01/01/2020",
        "Support End Date:":"01/01/2025",
        "List Price:":"4,377.72",
        "Applicable Discounts:":"0.00",
        "Final Price:":"4,377.72",
        "Invoicing Terms:":"Upfront"
     }
     """

  Scenario: User is able to review rescue quote preview Data Page
    When UI: User opens preview tab '[loc.QUOTE.PREVIEW.DATA]'
    And UI: User verifies page form labeled values
     """
     {"Coverage Period": "01/01/2020 to 01/01/2025"}
     """
    And UI: User verifies that asset 'HP DL380p Gen8 E5-2640 Base EU Svr' appeared on data table with attributes
    """
    {
     "Product No":"642107-421",
     "Description":"HP DL380p Gen8 E5-2640 Base EU Svr",
     "Serial Number":"CZ223100D8",
     "From Date": "25/08/2021",
     "To Date":"24/02/2022",
     "Quantity":"1",
     "Price":"£ 1,100.00"
    }
    """


  Scenario: User is able to review rescue quote preview Last Page
    When UI: User opens preview tab '[loc.QUOTE.PREVIEW.LAST]'
    And UI: User verifies that 'Last Page' preview tab is loaded