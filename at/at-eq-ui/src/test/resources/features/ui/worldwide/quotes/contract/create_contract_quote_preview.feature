@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_preview @contractquote @ww @localized
Feature: Ability to create worldwide contract quotes - Preview Step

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
    And UI: User waits until Discount quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Preview quote page is loaded

   Scenario: User is able to review quote preview First Page
    Then  UI: User verifies page form labeled values
     """
     {
        "Company":"matches:.*AT Company.*",
        "Contact Name":"matches:(AT Default Invoice Lastname|AT Lastname)",
        "Email":"matches:.*@.*mail.com.*",
                "Quotation Number:":"EPD-WW-",
        "Payment Terms:":"Credit"
     }
     """

  Scenario: User is able to review quote preview Data Page
    When UI: User opens preview tab '[loc.WW.CONTRACT.PREVIEW.DATA]'
    And UI: User verifies page form labeled values
     """
     {"Coverage Period": "01/08/2021* to 31/08/2022*"}
     """
     And UI: User verifies that asset 'HPE AT Product1 description' appeared on data table with attributes
    """
    {
     "Product Type":"at_sku_0001",
     "Description":"HPE AT Product1 description",
     "Service Level":"AT Service Level 1",
     "contains:Service SKU":"at_sku_00001",
     "From Date": "01/01/2021",
     "To Date":"01/01/2023",
     "Price":"$ 1,000.00"
    }
    """
    And UI: User verifies that asset 'HPE AT Product2 description' appeared on data table with attributes
    """
    {
     "Product Type":"at_sku_0002",
     "Description":"HPE AT Product2 description",
     "Service Level":"AT Service Level 2",
     "contains:Service SKU":"at_sku_00002",
     "From Date": "01/01/2021",
     "To Date":"01/01/2023",
     "Price":"$ 2,000.00"
    }
    """


  Scenario: User is able to review quote preview Last Page
    When UI: User opens preview tab '[loc.WW.CONTRACT.PREVIEW.LAST]'
    And UI: User verifies that 'Last Page' preview tab is loaded