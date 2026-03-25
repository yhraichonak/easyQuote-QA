@all @PrepareRescueQuoteCustomer @rescue_quote_mapping @localized
Feature: Ability to create rescue quotes - Quote Mapping Step

  Background:
    Given  UI: User is logged into system
    And UI: User opens the Importer Rescue Quote page
    And UI: User creates rescue quote for customer "AT Company [INDEX]"
    And UI: User waits until Import rescue quote page is loaded
    And UI: User uploads distributor file "distributor_files/rescue/AtDistributorFileRescue2.xlsx"
    And UI: User waits for success notification '[loc.QUOTE.SETUP.IMPORT_COMPLETED]' with 60 seconds timeout
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits until Mapping rescue quote page is loaded

  @severity=critical
  Scenario: User is able to specify mapping  for rescue quote
    When UI: User fills rescue quotes mapping attributes
    """
    { "Service Level Description": {"mappedHeader":"Support Package Description"}}
  """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits for success notification '[loc.QUOTE.MAPPING.COMPLETED]'
    Then UI: User waits until Review rescue quote page is loaded
    Then UI: User verifies that asset 'HP DL380p Gen8 E5-2640 Base EU Svr' appeared on data table with attributes
    """
    {
     "Product No":"642107-421",
     "Description":"HP DL380p Gen8 E5-2640 Base EU Svr",
     "Serial Number":"CZ223100D8",
     "From Date":"25/08/2021",
     "To Date":"24/02/2022",
     "Quantity":"1",
     "Price":"4377.72",
     "Searchable":"1086 8848 6906"
    }
    """


  Scenario Outline: User is not able to apply mapping without mandatory fields mapping for rescue quote
    When UI: User fills rescue quotes mapping attributes
    """
    { "<fieldName>": {"mappedHeader":null} }
    """
    Then UI: verify that field '<fieldName>' validation message appears '<fieldName> [loc.QUOTE.MAPPING.IS_REQUIRED]'
    Examples:
      | fieldName  |
      | Product No |
      | From Date  |
      | To Date    |
      | Price      |

  Scenario: User is able to apply mapping without mandatory fields mapping by setting default value for rescue quote
    When UI: User fills rescue quotes mapping attributes
    """
    {
     "2Service SKU": {"mappedHeader":"Service SKU", "makeEditable":"true"},
    "From Date": {"mappedHeader":null, "defaultValue": "true"},
    "To Date": {"mappedHeader":null, "defaultValue": "true"}
    }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for success notification
    And UI: User waits until Review rescue quote page is loaded

  Scenario: User is able to save mapping for rescue quote
    When UI: User fills rescue quotes mapping attributes
    """
    {

      "Description": {"mappedHeader":"Service Product Description"},
      "To Date": {"mappedHeader":"Warranty End Date"},
      "From Date": {"mappedHeader":null, "defaultValue":"true"}
    }
  """
    And UI: User saves stage '[loc.STAGES_EXTRA.MAPPING]'
    Then UI: User waits for success notification '[loc.QUOTE.MAPPING.COMPLETED]'
    And UI: User refreshes the page
    When UI: User verifies contract quotes mapping attributes
    """
    {
      "Description": {"mappedHeader":"Service Product Description"},
      "To Date": {"mappedHeader":"Warranty End Date"},
      "From Date": {"mappedHeader":null, "defaultValue":"true"}
      }
    """