@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_discounts @clearTestDiscount @ww @localized
Feature: Ability to create worldwide quotes - Discounts Step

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

#     And UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#     And UI: User fills assets fields '[prop.assetManualDetails]'
     And UI: User clicks '[loc.COMMON.NEXT]' button
     And UI: User waits until Assets Review quote page is loaded
     And UI: User accepts selected assets
     And UI: User waits until Margin & Tax quote page is loaded

   Scenario Outline: User is able to apply discounts
     Given The multi-year promotion has been configured ignoring existing
   """
    { "name":"at_multi_year", "vendor":"Cisco", "country":"United Kingdom",
      "durations":{"duration":{"duration":"2","value":"3"},"value":{"duration":"2","value":"3"}}}
  """
     And The promotion has been configured ignoring existing
  """
    { "name":"at_promotion",  "value":"4", "minimum_limit":"100", "vendor":"Cisco","country":"United Kingdom" }
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies <discount_type> Discount '<discountoption>'
    Then UI: Verify <discount_type> Discounts '<discount_variants>' are available for selection
    And UI: Verify <discount_type> Discount value '<discount_value>' is prefilled
    And UI: Verify total is recalculated based on discount '<discount_value>'
   Examples:
     | discount_type | discount_variants                  | discount_value | discountoption                     |
     | Pre-Pay       | 1 Years                            | 1.00           | 1 Years                            |
     | SN            | 5 SND                              | 5.00           | 5 SND                              |
     | Multi-Year    | 2 [loc.WW.CONTRACT.DISCOUNT.YEARS] | 3.00           | 2 [loc.WW.CONTRACT.DISCOUNT.YEARS] |
     | Promotion     | at_promotion                       | 4.00           | at_promotion                       |

  Scenario: User is able to apply multiple system discounts
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Pre-Pay Discount '1 Years'
    And UI: User applies SN Discount '5 SND'
    And UI: Verify total is recalculated based on discount '6.00'

  @severity=critical
  Scenario: User is able to apply custom discount
    Given UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Custom Discount '5.00'
    And UI: Verify total is recalculated based on discount '5.00'

  Scenario: User is able to apply Multi-Year promotion only for target country
    Given The multi-year promotion has been configured ignoring existing
   """
    { "name":"at_multi_year_non_uk", "vendor":"Cisco", "country":"United States",
      "durations":{"duration":{"duration":"2","value":"3"},"value":{"duration":"2","value":"3"}}}
  """
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Multi-Year Discount
    Then UI: Verify Multi-Year Discounts 'at_multi_year_non_uk' are not available for selection
  @skip
  Scenario: User is able to apply SND only for target vendor
    Given The snd promotion has been configured ignoring existing
   """
    { "name":"at_snd_non_lenovo", "value":"2","vendor":"Cisco", "country":"United Kingdom"}
  """
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User applies SN Discount 'at_snd_non_lenovo'
    And UI: Verify total is recalculated based on discount '0.00'

  Scenario: User is able to apply Promotion only for exceeding minimum limit
    Given The promotion has been configured ignoring existing
   """
    {"name":"at_promotion_huge_limit", "value":"2", "minimum_limit":"900000", "vendor":"Cisco", "country":"United Kingdom"}
  """
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Promotion Discount 'at_promotion_huge_limit'
    And UI: Verify total is recalculated based on discount '0.00'

  @severity=critical
  Scenario Outline: User is not able to set invalid custom discount
    Given UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Custom Discount '<discount_value>'
    And UI: User waits for error notification '<error>'
    Examples:
      | discount_value | error                                            |
      | blah           |The custom discount must be a number.       |
      | -1             | The custom discount must be at least 0.          |
      | 101            | The custom discount may not be greater than 100. |

  @severity=critical
  Scenario: User is able to save step data
    Given UI: User clicks '[loc.COMMON.NEXT]' button
    When UI: User waits until Discount quote page is loaded
    And UI: User applies Custom Discount '5.00'
    And UI: User saves stage '[loc.QUOTE.GO.DISCOUNT]'
    Then UI: User waits for success notification 'Discount is saved'
    And UI: User refreshes the page
    And UI: Verify total is recalculated based on discount '5.00'

  @severity=critical
  Scenario: User is able to go Next page with system discounts applied
    Given UI: User waits until Margin & Tax quote page is loaded
    When UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Pre-Pay Discount '1 Years'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Preview quote page is loaded

  @severity=critical
  Scenario: User is able to go Bac page with system discounts applied
    Given UI: User clicks '[loc.COMMON.NEXT]' button
    When UI: User waits until Discount quote page is loaded
    And UI: User applies SN Discount '5 SND'
    And UI: User saves stage '[loc.QUOTE.GO.DISCOUNT]'
    Then UI: User waits for success notification 'Discount is saved'
    And UI: User clicks '[loc.COMMON.BACK]' button
    And UI: User waits until Margin & Tax quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: Verify total is recalculated based on discount '5.00'