@all @contractquote @ClearTestWWQuote @ClearTestOpportunity @ww_quote_discounts @ww @localized
Feature: Ability to create worldwide contract quotes - Discounts Step

  Background:
    Given Worldwide contract quote is prepared
    And UI: User is logged into system
    And UI: User opens 'Contract Opportunity' quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User changes contract quotes attributes
    """
    { "company":"Europlus Direct", "quote_expiry":"22/20/2022", "quote_currency":"USD - US Dollar","payment_terms":"Credit"}
    """
    And UI: User changes contract quotes supplier 'Orion' attributes
    """
      {"vendors":"Cisco", "country":"US - United States","quote_currency":"USD - US Dollar","distribution_currency":"USD - US Dollar",
        "distributor_file":"distributor_files/ATDistributorFile.xlsx",  "buy_price":"1000","buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"}
    """
    When UI: User selects contract quotes supplier 'Orion' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Orion' contacts 'AT'
    And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
    Then UI: User waits for success notification
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping quote page is loaded
    When UI: User fills contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"Date1"},
      "To Date": {"mappedHeader":"Date2"},
      "2Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
      "Serial Number": {"mappedHeader":"Serial Number", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
    }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping Review quote page is loaded
    And UI: User generates serial numbers for all table items
    And UI: User selects all items from data table
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Margin & Tax quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is able to apply system defined discounts
    Given The multi-year promotion has been configured ignoring existing
   """
    { "name":"at_multi_year", "vendor":"Cisco", "country":"United Kingdom",
      "durations":{"duration":{"duration":"2","value":"3"},"value":{"duration":"2","value":"3"}}}
  """
    And UI: User waits until Discount quote page is loaded
    And UI: User applies Multi-Year Discount '2 [loc.WW.CONTRACT.DISCOUNT.YEAR]'
    And UI: Verify total is recalculated based on discount '3.00'

  Scenario: User is able to apply custom discounts
    Given UI: User waits until Discount quote page is loaded
    And UI: User applies Multi-Year Discount '2 [loc.WW.CONTRACT.DISCOUNT.YEAR]'
    And UI: User applies Custom Discount '10'
    And UI: Verify total is recalculated based on discount '10.00'