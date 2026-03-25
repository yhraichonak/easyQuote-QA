@all @contractquote @ClearTestOpportunityForSuite  @ClearTestWWQuote @ClearTestOpportunity
@ClearTestContact @ClearTestData @ww_quote_mapping @ww @localized
Feature: Ability to create worldwide contract quotes - Mapping creation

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
        "distribution_expiry_date":"24/12/2023"}
    """
    When UI: User selects contract quotes supplier 'Orion' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Orion' contacts 'AT'
    And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
    Then UI: User waits for success notification
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping quote page is loaded

  Scenario: User is able to apply mapping
    When UI: User fills contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true", "defaultValue": null},
      "Price": {"mappedHeader":"Price", "makeEditable":"true"},   "Description": {"mappedHeader":"Description", "makeEditable":"true"},
      "searchable": {"mappedHeader":"Searchable", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true", "defaultValue": null}
    }
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User waits until Mapping Review quote page is loaded
    Then UI: User verifies that asset 'at_sku_0001' appeared on data table with attributes
    """
    {
     "contains:Service SKU":"at_sku_00001",
     "Description":"HPE AT Product1 description",
     "Serial Number":"at_serial_0001",
     "From Date":"Input:matches:.*(01.01.2021|31.12.2020).*",
     "To Date":"Input:matches:.*(01.01.2023|31.12.2022).*",
     "Quantity":"1",
     "Price":"1000.00",
     "searchable":"London",
     "Service Level":"Input:AT Service Level 1"
    }
    """
    And UI: User verifies that asset 'at_sku_0002' appeared on data table with attributes
    """
    {
     "contains:Service SKU":"at_sku_00002",
     "Description":"HPE AT Product2 description",
     "Serial Number":"at_serial_0002",
     "From Date":"Input:matches:.*(01.01.2021|31.12.2020).*",
     "To Date":"Input:matches:.*(01.01.2023|31.12.2022).*",
     "Quantity":"1",
     "Price":"2000.00",
     "searchable":"Paris",
     "Service Level":"Input:AT Service Level 2"
    }
    """

  Scenario Outline: User is not able to apply mapping without mandatory fields mapping
    When UI: User fills contract quotes mapping attributes
    """
    { "<fieldName>": {"mappedHeader":null, "makeEditable":"false"} }
    """
    Then UI: verify that field '<fieldName>' validation message appears '<fieldName> is required'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for error notification '[loc.WW.CONTRACT.MAPPING.REVIEW_MANDATORY]'
    Examples:
      | fieldName     |
      | Product Type  |
      | Service SKU   |
      | Serial Number |
      | From Date     |
      | To Date       |
      | Price         |
      | Service Level |

  Scenario: User is able to apply mapping without mandatory fields mapping by making it editable
    When UI: User fills contract quotes mapping attributes
    """
  {
   "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
   "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
   "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true", "defaultValue": null},
   "Service Level": {"mappedHeader":null, "makeEditable":"true", "defaultValue": null}
   }
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User waits until Mapping Review quote page is loaded


  Scenario: User is able to apply mapping non-mandatory fields mapping making it editable
    When UI: User fills contract quotes mapping attributes
    """
  {
   "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
   "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
   "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true", "defaultValue": null},
   "Service Level": {"mappedHeader":null, "makeEditable":"true", "defaultValue": null}
   }
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User waits until Mapping Review quote page is loaded

  Scenario: User is able to apply mapping without mandatory fields mapping by setting default value
    When UI: User fills contract quotes mapping attributes
    """
    {
    "From Date": {"mappedHeader":null, "defaultValue": "true", "makeEditable":"false"},
    "To Date": {"mappedHeader":null, "defaultValue": "true", "makeEditable":"false"}
    }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User waits until Mapping Review quote page is loaded

  Scenario: User is able to save mapping
    When UI: User fills contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"Date1", "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":"Date2", "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
      "Price": {"mappedHeader":"Price", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
    }
  """
    And UI: User saves stage '[loc.STAGES_EXTRA.MAPPING]'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.MAPPING.CONTROL_MAPPING_UPDATED]'
    And UI: User refreshes the page
    When UI: User verifies contract quotes mapping attributes
    """
    {
      "From Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "To Date": {"mappedHeader":"", "makeEditable":"true", "defaultValue": "true"},
      "Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
       "Price": {"mappedHeader":"Price", "makeEditable":"true"},
      "Service Level": {"mappedHeader":"Service Level", "makeEditable":"true"}
      }
    """
