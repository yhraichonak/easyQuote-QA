@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_margin_tax @ww @localized
Feature: Ability to create worldwide quotes - Margin Tax Step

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
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    And UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User accepts selected assets
    And UI: User waits until Margin & Tax quote page is loaded

  @severity=critical
  Scenario Outline: User is able to apply margin
    When UI: User applies margin '<margin>'
    Then UI: User verifies the Final Margin updated according to margin '<margin>'
    Examples:
      | margin |
      | 20     |

  @ClearTestData
  Scenario Outline: User is  not able to apply invalid margin
    When UI: User applies margin '<marginValue>'
    Then  UI: Verify that page contains validation error "<message>"
    And UI: Verify that button '[loc.COMMON.NEXT]' is disabled
    And UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    Examples:
      | marginValue | message                |
      |             | [loc.FORM.MARGIN_VALUE] |
      | blah        | [loc.WW.PACK.MARGIN.NUMERIC_ERROR]  |
      | -2          | [loc.WW.PACK.MARGIN.POSITIVE_ERROR] |

  @severity=critical
  Scenario Outline: User is able to apply tax
    When UI: User applies tax '<tax>'
    Then UI: User verifies the Tax on Quote Summary updated according to tax '<tax>'
    Examples:
      | tax |
      | 15  |

  Scenario Outline: User is  not able to apply invalid tax
    When UI: User applies tax '<taxValue>'
    Then  UI: Verify that page contains validation error "<message>"
    And UI: Verify that button '[loc.COMMON.NEXT]' is disabled
    And UI: Verify that button '[loc.COMMON.SAVE]' is disabled
    Examples:
      | taxValue | message                         |
      |             | [loc.FORM.TAX_VALUE]        |
      | blah        | [loc.WW.PACK.MARGIN.NUMERIC_ERROR]  |
      | -20         |[loc.WW.PACK.MARGIN.POSITIVE_ERROR] |

  @severity=critical
  Scenario Outline: User is able to save stage
    When UI: User applies margin '<margin>'
    When UI: User applies tax '<tax>'
    And UI: User saves stage '[loc.WW.PACK.GO.MARGIN]'
    Then UI: User waits for success notification '[loc.WW.PACK.MARGIN.MARGIN_DONE]'
    And UI: User refreshes the page
    Then UI: User verifies the Final Margin updated according to margin '<margin>'
    And UI: User verifies the Tax on Quote Summary updated according to tax '<tax>'
    Examples:
      | margin | tax |
      | 20     | 10  |

  @severity=critical
  Scenario: User is able to go Next page without taxes and margins
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
