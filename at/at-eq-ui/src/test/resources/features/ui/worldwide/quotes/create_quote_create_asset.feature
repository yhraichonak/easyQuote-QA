@all @ClearTestOpportunityForSuite  @ClearTestWWQuote @ClearTestOpportunity @ClearTestContact @ww_quote_create_asset @ww @localized
Feature: Ability to create worldwide quotes - Create Assets Step

  Scenario: User is able to add asset items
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
    {  "vendor":"CIS - Cisco", "serialNumber":"1111", "sku":"2222", "productName":"product", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"2", "listPrice":"2.0000", "buyPrice":"2", "buyCurrency":"USD - US Dollar",
        "margin":"0", "exchangeMargin":"0.5", "country":"US - United States", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User saves stage '[loc.WW.PACK.GO.CREATE]'
    Then UI: User waits for success notification '[loc.WW.PACK.ASSET.ALERTS.ASSETS_ADDED]'
    And UI: User refreshes the page
    And UI: User verifies asset attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"1111", "sku":"2222", "productName":"product", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"2", "listPrice":"2.0000", "buyPrice":"2", "buyCurrency":"USD - US Dollar",
        "margin":"0", "exchangeMargin":"0.5", "country":"US - United States", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """

  Scenario Outline: User is not able to add asset items with invalid data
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
    {  "vendor":<vendor>, "serialNumber":"1111", "sku":"2222", "productName":"product", "expiry":<expiry>,
        "serviceLevel":<serviceLevel>, "serviceSku":<serviceSku>, "listPrice":<listPrice>, "buyPrice":<buyPrice>,
        "buyCurrency":"USD - US Dollar", "margin":"0", "country":"US - United States",
        "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    Then UI: Verify that page contains validation error "<errorMessage>"
    And UI: Verify that button '[loc.COMMON.NEXT]' is disabled
    Examples:
      | vendor        | expiry       | serviceLevel | serviceSku | listPrice | buyPrice | errorMessage       |
      | "CIS - Cisco" | "blah"       | "1"          | "2"        | "2.0000"  | "2"      | [loc.FORM.DATE_INVALID]       |
      | "CIS - Cisco" | ""           | "1"          | "2"        | "2.0000"  | "2"      |  [loc.COMMON.REQUIRED]            |
      | "CIS - Cisco" | "09/08/2022" | ""           | "2"        | "2.0000"  | "2"      | [loc.COMMON.REQUIRED]              |
      | "CIS - Cisco" | "09/08/2022" | "1"          | ""         | "2.0000"  | "2"      | [loc.COMMON.REQUIRED]              |
      | "CIS - Cisco" | "09/08/2022" | "1"          | "2"        | ""        | "2"      | [loc.COMMON.REQUIRED]              |
      | "CIS - Cisco" | "09/08/2022" | "1"          | "2"        | "qwe"     | "2"      | [loc.FORM.AMOUNT_INVALID] |
      | "CIS - Cisco" | "09/08/2022" | "1"          | "2"        | "2.0000"  | ""       | [loc.COMMON.REQUIRED]              |
      | "CIS - Cisco" | "09/08/2022" | "1"          | "2"        | "2.0000"  | "asd"    | [loc.FORM.AMOUNT_INVALID]  |

  #TODO: Technically not possible to set empty machine
#  Scenario Outline: User is not able to add asset items with invalid data
#    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
#    And UI: User is logged into system
#    When UI: User opens Assets Creation quote page
#    And UI: User clear assets
#    And UI: User clicks Add Asset button
#    And UI: User creates asset with attributes
#    """
#    {  "vendor":<vendor>, "serialNumber":"1111", "sku":"2222", "productName":"product", "expiry":<expiry>,
#        "serviceLevel":<serviceLevel>, "serviceSku":<serviceSku>, "listPrice":<listPrice>, "buyPrice":<buyPrice>,
#        "buyCurrency":"USD - US Dollar", "margin":"0", "exchangeMargin":"0.5", "country":"US - United States",
#        "machineAddress":<machineAddress>}
#    """
#    Then UI: Verify that page contains validation error "<errorMessage>"
#    And UI: Verify that button 'Next' is disabled
#    Examples:
#      | vendor        | expiry       | serviceLevel | serviceSku | listPrice | buyPrice | machineAddress  | errorMessage       |
#      | "CIS - Cisco" | "09/08/2022" | "1"          | "2"        | "2.0000"  | "2"      | null            | Required           |

  Scenario: User is able to add asset item from excel
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    And UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
    And UI: User verifies asset attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"matches:serial.*", "sku":"matches:sku.*", "productName":"System x3650 M4", "expiry":"02/28/2023",
        "serviceLevel":"Essential service", "serviceSku":"service sku", "listPrice":"1000", "buyCurrency":"GBP - British Pound Sterling"}
    """

  Scenario: User is able to upload asset items from file
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    When UI: User opens Assets Upload quote page
    And UI: User uploads assets from file 'uploadAssets.xlsx' with mapping
    """
    {
    "vendor":"Vendor", "serial_no":"Serial No",  "sku":"Product No", "product_name":"Product Name",
    "expiry_date":"Expiry Date","service_level_description":"Service Level", "price":"Unit Price"
    }
    """
    And UI: User verifies that asset 'System x3650 M4' appeared on data table with attributes
    """
    {
     "[loc.WW.PACK.ASSET.VENDOR]":"LEN - Lenovo",
     "[loc.WW.PACK.ASSET.SNO]":"Input:06BYPKV",
     "[loc.WW.PACK.ASSET.SKU]":"7915C3M",
     "[loc.WW.PACK.ASSET.PRODUCT_NAME]":"System x3650 M4",
     "[loc.WW.PACK.ASSET.EXPIRY]":"02/28/2021",
     "[loc.WW.PACK.ASSET.SLA]":"Essential service",
     "[loc.WW.PACK.ASSET.LIST_PRICE]":"Input:500.0000",
     "[loc.WW.PACK.ASSET.BUY_CURRENCY]":"GBP - British Pound Sterling"
    }
    """

  Scenario: User is able to check warranty for uploaded asset - Lenovo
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
    When UI: User opens Assets Upload quote page
    And UI: User uploads assets from file 'uploadAssetsLEN.xlsx' with mapping
    """
    {
    "vendor":"Vendor", "serial_no":"Serial No",  "sku":"Product No",
    "expiry_date":"Expiry Date","service_level_description":"Service Level", "price":"Unit Price"
    }
    """
    And UI: User verifies that asset 'KQ0KN24' appeared on data table with attributes
    """
    {
     "[loc.WW.PACK.ASSET.VENDOR]":"LEN - Lenovo",
     "[loc.WW.PACK.ASSET.SNO]":"Input:KQ0KN24",
     "[loc.WW.PACK.ASSET.SKU]":"Input:7914AC1",
     "[loc.WW.PACK.ASSET.EXPIRY]":"02/28/2021",
     "[loc.WW.PACK.ASSET.SLA]":"Input:Essential service",
     "[loc.WW.PACK.ASSET.LIST_PRICE]":"Input:500.0000",
     "[loc.WW.PACK.ASSET.BUY_CURRENCY]":"GBP - British Pound Sterling"
    }
    """
    When UI: User checks warranty for the assets
    And UI: User verifies that asset 'System x3550 M4' appeared on data table

   @skip
  Scenario: User is able to check warranty for uploaded asset - HPE
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    When UI: User opens Assets Upload quote page
    And UI: User uploads assets from file 'uploadAssetsHPE.xlsx' with mapping
    """
    {
    "vendor":"Vendor", "serial_no":"Serial No",  "sku":"Product No", "product_name":"Product Name",
    "expiry_date":"Expiry Date","service_level_description":"Service Level", "price":"Unit Price"
    }
    """
    And UI: User verifies that asset 'System x3650 M4' appeared on data table with attributes
    """
    {
     "Vendor":"HPE - Hewlett Packard Enterprise",
     "Serial No.":"Input:CZ153000NW",
     "Sku":"Input:768729-421",
     "Product Name":"Input:System x3650 M4",
     "Expiry":"02/28/2021",
     "Service Level":"Input:Essential service",
     "List Price":"Input:500.0000",
     "Buy Currency":"GBP - British Pound Sterling"
    }
    """
    When UI: User checks warranty for the assets
    Then UI: User verifies that asset 'Essential service' exists on data table with attributes
   """
   { "Product Name":"HP ML310eGen8v2 E3-1241v3 Perf EU Svr", "Expiry":"10/31/2022"}
   """
   @skip
  Scenario: User is able to check warranty for uploaded asset - Dell
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    When UI: User opens Assets Upload quote page
    And UI: User uploads assets from file 'uploadAssetsDELL.xlsx' with mapping
    """
    {
    "vendor":"Vendor", "serial_no":"Serial No",  "sku":"Product No", "product_name":"Product Name",
    "expiry_date":"Expiry Date","service_level_description":"Service Level", "price":"Unit Price"
    }
    """
    And UI: User verifies that asset 'System x3650 M4' appeared on data table with attributes
    """
    {
     "Vendor":"DEL - Dell",
     "Serial No.":"Input:5QE0RCHD",
     "Sku":"Input:9BJ13F-305",
     "Product Name":"Input:System x3650 M4",
     "Expiry":"02/28/2021",
     "Service Level":"Input:Essential service",
     "List Price":"Input:500.0000",
     "Buy Currency":"GBP - British Pound Sterling"
    }
    """
    When UI: User checks warranty for the assets
    Then UI: User verifies that asset 'Essential service' exists on data table with attributes
   """
   { "Product Name":"HP ML310eGen8v2 E3-1241v3 Perf EU Svr", "Expiry":"10/31/2022"}
   """

  Scenario: User is able to check warranty for uploaded asset - negative
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page
    And UI: User clear assets
    When UI: User opens Assets Upload quote page
    And UI: User uploads assets from file 'uploadAssetsNegative.xlsx' with mapping
    """
    {
    "vendor":"Vendor", "serial_no":"Serial No",  "sku":"Product No", "product_name":"Product Name",
    "expiry_date":"Expiry Date","service_level_description":"Service Level", "price":"Unit Price",
    "buyPrice":"Buy Price", "country":"Country"
    }
    """
    When UI: User checks warranty for the assets
    Then UI: User waits for error notification '[loc.WW.PACK.ASSET.ALERTS.NO_VALID_RECORD]'

  Scenario: User is able to apply margin during the asset creation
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
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"skuc", "productName":"product", "expiry":"09/08/2022",
        "serviceLevel":"1", "serviceSku":"2", "listPrice":"500", "buyPrice":"500", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"10", "country":"US - United States", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User saves stage '[loc.WW.PACK.GO.CREATE]'
    Then UI: User waits for success notification '[loc.WW.PACK.ASSET.ALERTS.ASSETS_ADDED]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    When UI: User waits until Assets Review quote page is loaded
    And UI: User verifies that asset 'product' exists on data table with attributes
    """
    { "[loc.WW.PACK.ASSET.BUY_PRICE]":"500.00","[loc.WW.PACK.ASSET.MARGIN]":"10.0"}
    """
    And UI: User accepts selected assets
    And UI: User waits until Margin & Tax quote page is loaded
    Then UI: User verifies the Margin Percentage value is '10.0'
