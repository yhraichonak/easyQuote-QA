@all @contractquote @ClearTestWWQuote @ClearTestOpportunity @ww_quote_margin_tax @ww @localized
Feature: Ability to create worldwide contract quotes - Margin Tax Step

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

  @severity=critical
  Scenario Outline: User is able to apply margin
    When UI: User applies margin '<margin>'
    Then UI: User verifies the Final Margin updated according to margin '<margin>'
    Examples:
      | margin |
      | 20     |


  @severity=critical
  Scenario Outline: User is able to apply tax
    When UI: User applies tax '<tax>'
    Then UI: User verifies the Tax on Quote Summary updated according to tax '<tax>'
    Examples:
      | tax |
      | 15  |

  @severity=critical
  Scenario Outline: User is able to save stage
    When UI: User applies margin '<margin>'
    When UI: User applies tax '<tax>'
    And UI: User saves stage '[loc.STAGES_EXTRA.MARGIN_AND_TAX]'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MARGIN.SAVED]'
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
