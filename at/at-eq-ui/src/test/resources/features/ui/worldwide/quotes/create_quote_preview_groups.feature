@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_preview @ww @localized
Feature: Ability to create worldwide quotes - Review Groups Step

  @ClearTestData
  Scenario: User is able to review quote preview Data Page with groups
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Opportunity quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Quote Setup quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Creation quote page is loaded
    And UI: User clear assets
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"Product 1", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User clicks Add Asset button
   And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"Product 2", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":" Product 3", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group_1' for query 'Product 1'
    And UI: User creates asset group 'at_group_2' for query 'Product 2'
    And UI: User accepts assets group 'at_group_1,at_group_2'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    Then UI: User waits until Margin & Tax quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Preview quote page is loaded

    When UI: User opens preview tab '[loc.QUOTE.PREVIEW.DATA]'
    And UI: User verifies page form labeled values
     """
     { "Coverage Period": "31/07/2021* to 30/08/2022*"}
     """
    And UI: User verifies that asset group 'at_group_1' appeared on data table
    And UI: User verifies that asset group 'at_group_2' appeared on data table