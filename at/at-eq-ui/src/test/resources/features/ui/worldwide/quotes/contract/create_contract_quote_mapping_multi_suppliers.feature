@all @contractquote @ClearTestOpportunityForSuite  @ClearTestWWQuote @ClearTestOpportunity
@ClearTestContact @ClearTestData @multisuppliers @ww_quote_mapping @ww @localized
Feature: Ability to create worldwide contract quotes - Mapping creation

  Scenario:  User is able to apply multiple mappings for several suppliers
      Given Worldwide contract quote is prepared from file 'testdata/parallel/Opportunities-contract-multisuppliers-[INDEX].xlsx'
      And UI: User is logged into system
      And UI: User opens 'Contract Opportunity' quote page
      And UI: User changes End customer to 'AT Company [INDEX]'
      And UI: User changes Primary Account Contact to 'mail.com'
     And UI: User updates quote opportunity with attributes
    """
    {"suppliers":[{"Country":"USA", "Supplier":"Arrow"}]}
    """
      And UI: User clicks '[loc.COMMON.NEXT]' button
      And UI: User waits until Contract Quote Setup quote page is loaded
      And UI: User changes contract quotes attributes
   """
    {
     "company":"Europlus Direct",
     "quote_expiry":"22/20/2022",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"
    }
    """
      And UI: User changes contract quotes supplier 'Arrow' attributes
    """
      {"vendors":"Cisco",
        "country":"US - United States",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"distributor_files/ATDistributorFile.xlsx",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"}
    """
    When UI: User selects contract quotes supplier 'Arrow' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Arrow' contacts 'AT'
      And UI: User changes contract quotes supplier 'Orion' attributes
    """
      {"vendors":"Lenovo",
        "country":"GB - United Kingdom",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"distributor_files/ATDistributorFile.xlsx",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"}
    """
    When UI: User selects contract quotes supplier 'Orion' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Orion' contacts 'AT'
      And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
      Then UI: User waits for success notification
      And UI: User clicks '[loc.COMMON.NEXT]' button
      And UI: User waits until Mapping quote page is loaded
      When UI: User fills contract quotes mapping for supplier 'Arrow' attributes
      """
      {
        "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
        "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
        "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
        "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
      }
    """
    When UI: User fills contract quotes mapping for supplier 'Orion' attributes
      """
      {
        "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
        "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
        "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"false"},
        "Service Level": {"mappedHeader":"Service Level", "makeEditable":"false"}
      }
    """
     And UI: User saves stage '[loc.STAGES_EXTRA.MAPPING]'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User refreshes the page
    Then UI: User verifies supplier 'Arrow' contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
      }
     """
     And UI: User verifies supplier 'Orion' contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"false"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"false"}
      }
     """