@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_review_asset @ww @localized
Feature: Ability to create worldwide quotes - Review Assets Step

  Background:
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
    {  "vendor":"CIS - Cisco", "serialNumber":"[UNIQUE]06BYPKV", "sku":"[UNIQUE]7915C3M", "productName":"Product 1", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"[UNIQUE]06BYPKX", "sku":"[UNIQUE]7915C3N", "productName":"Product 2", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0",  "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"[UNIQUE]06BYPKY", "sku":"[UNIQUE]7915C3O", "productName":" Product 3", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0",  "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """

  Scenario: User is able to accept all reviewed assets
#     When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#     And UI: User fills assets fields '[prop.assetManualDetails]'
     And UI: User clicks '[loc.COMMON.NEXT]' button
     And UI: User waits until page is loaded
     And UI: User waits until Assets Review quote page is loaded
     And UI: User accepts selected assets
     And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
     Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is able to accept some reviewed assets
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User accepts assets 'Product 1,Product 3'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is not able to reject all assets
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    When UI: User clicks '[loc.QUOTE.REVIEW.REJECT_SELECTED]' button
    And UI: User waits for error notification '[loc.WW.PACK.REVIEW.ALERTS.ALL_SELECTED]'

  Scenario: User is able to reject some reviewed assets
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User rejects assets 'Product 1,Product 3'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is able to reject none reviewed assets
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    When UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User unselect all items from reviewed assets table
    When UI: User clicks '[loc.QUOTE.REVIEW.REJECT_SELECTED]' button
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    Then UI: User waits until Margin & Tax quote page is loaded

  Scenario: User is able to save Assets Review stage with assets selected
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    When UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User saves stage '[loc.WW.PACK.GO.REVIEW]'
    Then UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    And UI: User refreshes the page
    Then UI: User verifies that asset '06BYPKV' is present in data table

  Scenario: User is not able to save Assets Review stage without assets selected
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2023",
        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
        "margin":"0", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
#    When UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    When UI: User unselects all items from data table
    And UI: User saves stage '[loc.WW.PACK.GO.REVIEW]'
    Then UI: User waits for error notification '[loc.WW.PACK.REVIEW.ALERTS.NO_SELECTION]'

#ASSET GROUPS

  Scenario Outline: User is able to create group while reviewing assets
#    When UI: User creates asset from clipboard
#    """
#    Cisco	[UNIQUE]06BYPKV	[UNIQUE]7915C3M	Product 1	02/28/2021	Essential service	service sku	500	GB
#    Cisco	[UNIQUE]06BYPKX	[UNIQUE]7915C3N	Product 2	02/28/2021	Essential service	service sku	500	GB
#    Cisco	[UNIQUE]06BYPKY	[UNIQUE]7915C3O	Product 3	02/28/2021	Essential service	service sku	500	GB
#    """
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group' for query '<query>'
    And UI: User accepts assets group 'at_group'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    Then UI: User waits until Margin & Tax quote page is loaded
    Examples:
      | query     | description       |
      | Product 2 | by product name   |
      | 7915C3M   | by SKU            |
      | 06BYPKY   | by product number |

  Scenario: User is able to modify group while reviewing assets
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group' for query 'Product'
    And UI: User edits asset group 'at_group' to name 'at_group_edited' search query 'Product' selected items 'Product 2,Product 3'
    And UI: User verifies that asset group 'at_group_edited' appeared on data table

  Scenario: User is able to delete group while reviewing assets
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group' for query 'Product'
    And UI: User deletes asset group 'at_group'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.GROUP_DELETE]'
    And UI: User verifies that asset group 'at_group_edited' disappeared from data table

  Scenario: User is able to move assets from one group to another
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until page is loaded
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group_1' for query 'Product 1'
    And UI: User creates asset group 'at_group_2' for query 'Product 2'
    And UI: User moves asset from group 'at_group_1' to group 'at_group_2'
    And UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.ITEM_MOVED]'
    And UI: User verifies that asset group 'at_group_1' appeared on data table with attributes '{"[loc.WW.PACK.REVIEW.GROUP.COUNT]":"0"}'
    And UI: User verifies that asset group 'at_group_2' appeared on data table with attributes '{"[loc.WW.PACK.REVIEW.GROUP.COUNT]":"2"}'

  Scenario: User is able to save Assets Review stage with multiple groups
#    When UI: User creates asset from clipboard '[prop.defaultAssetsCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group_1' for query 'Product 1'
    And UI: User creates asset group 'at_group_2' for query 'Product 2'
    When UI: User selects all items from data table
    And UI: User saves stage '[loc.WW.PACK.GO.REVIEW]'
    Then UI: User waits for success notification '[loc.WW.PACK.REVIEW.ALERTS.QUOTE_SAVED]'
    When UI: User refreshes the page
    Then UI: User verifies that asset group 'at_group_1' appeared on data table
    And UI: User verifies that asset group 'at_group_2' appeared on data table

  Scenario: User is not able to save Assets Review stage without groups selected
#    And UI: User clicks Add Asset button
#    And UI: User creates asset with attributes
#    """
#    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2023",
#        "serviceLevel":"1", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"GBP - British Pound Sterling",
#        "margin":"0", "exchangeMargin":"0.5", "country":"GB - United Kingdom", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
#    """
#    When UI: User creates asset from clipboard '[prop.defaultAssetCSV]'
#    And UI: User fills assets fields '[prop.assetManualDetails]'
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User creates asset group 'at_group_1' for query 'Product 1'
    And UI: User saves stage '[loc.WW.PACK.GO.REVIEW]'
    Then UI: User waits for error notification '[loc.WW.PACK.REVIEW.ALERTS.NO_GROUP]'
