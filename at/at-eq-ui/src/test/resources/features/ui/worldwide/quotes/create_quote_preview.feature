@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_preview @ww @localized
Feature: Ability to create worldwide quotes - Review Step

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Opportunity quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Quote Setup quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "exchangeMargin":"0.5", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    And UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User accepts selected assets
    And UI: User waits until Margin & Tax quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User waits until Discount quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Preview quote page is loaded

   Scenario: User is able to review quote preview First Page
    Then  UI: User verifies page form labeled values
     """
     {
        "Quotation Number:":"EPD-WW-",
        "Payment Terms:":"30 Days",
        "Company:":"matches:.*AT Company.*",
        "End Customer:":"matches:.*AT Company.*",
        "Contact Name:[0]":"matches:(AT Lastname|AT Default Invoice Lastname)",
        "Email:[0]":"matches:.*@.*mail.com.*",
        "Country:[1]":"GB",
        "Contact Name:[1]":"AT Lastname",
        "Email:[1]":"matches:.*@.*mail.com.*"
     }
     """
    Then  UI: User verifies page form labeled values
     """
     {
        "Quotation Number:":"EPD-WW-",
        "Payment Terms:":"30 Days"
     }
     """

  Scenario: User is able to review quote preview Data Page
    When UI: User opens preview tab '[loc.QUOTE.PREVIEW.DATA]'
    And UI: User verifies page form labeled values
     """
     {"Coverage Period": "01/08/2021* to 31/08/2022*"}
     """
     And UI: User verifies that asset 'System x3650 M4' appeared on data table with attributes
    """
    {
     "Vendor":"CIS",
     "Serial Number":"serial",
     "Product Type":"sku",
     "Description":"System x3650 M4",
     "Service Level":"1",
     "Service SKU":"service sku",
     "Price":"£ 1,000.00",
     "Machine Address":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"
    }
    """


  Scenario: User is able to review quote preview Last Page
    When UI: User opens preview tab '[loc.QUOTE.PREVIEW.LAST]'
    And UI: User verifies that 'Last Page' preview tab is loaded