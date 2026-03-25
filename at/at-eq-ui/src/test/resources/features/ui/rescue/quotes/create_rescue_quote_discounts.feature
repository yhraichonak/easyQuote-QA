@all @PrepareRescueQuoteCustomer @rescue_quote_discount @localized
Feature: Ability to create rescue quotes - Quote Discount Step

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

  @severity=critical
  Scenario Outline: User is able to apply discounts
    Given The multi-year promotion has been configured ignoring existing
   """
    { "name":"at_multi_year", "vendor":"Cisco", "country":"United Kingdom",
      "durations":{"duration":{"duration":"2","value":"3"},"value":{"duration":"2","value":"3"}}}
  """
    And The promotion has been configured ignoring existing
  """
    { "name":"at_promotion_rescue",  "value":"4", "minimum_limit":"100", "vendor":"Cisco","country":"United Kingdom" }
  """

    And UI: User applies <discount_type> Discount '<discountoption>' to the rescue quote
    Then UI: Verify <discount_type> Discounts '<discount_variants>' are available for the rescue quote
    And UI: Verify <discount_type> Discount value '<discount_value>' is prefilled for the rescue quote
    Examples:
      | discount_type | discount_variants         | discount_value | discountoption            |
      | Pre-Pay       | 1 Years                   | 1.00           | 1 Years                   |
      | SN            | 5 SND                     | 5.00           | 5 SND                     |
      | Multi-Year    | 2 Years                   | 3.00           | 2 Years                   |
      | Promotion     | at_promotion_rescue Years | 4.00           | at_promotion_rescue Years |


  @severity=critical
  Scenario: User is able to apply custom discount
    Given UI: User applies Custom Discount '5.00' to the rescue quote
    Then UI: User verifies the remaining discount is '69.87'
