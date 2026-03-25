@all @asset @ClearTestAsset @ClearTestAddress @localized
Feature: Assets operations

  @severity=critical
  Scenario Outline: User is able to create asset
    Given UI: User is logged into system
    When UI: The user creates asset
    """
    {
       "vendor":"<vendor>",
       "serialNumber":"<serial_N>",
       "productNumber":"<product_N>",
       "category":"<category>",
       "description": "<description>",
       "baseWarrantyStart":"<baseStart>",
       "baseWarrantyEnd":"<baseEnd>",
       "activeWarrantySameAsBase":"<same>",
       "activeWarrantyStart":"<activeStart>",
       "activeWarrantyEnd":"<activeEnd>",
       "address":<address>
    }
    """
    Then UI: User waits for success notification '[loc.ASSET.CREATED]'
    And UI: Verify the asset in the table
    Examples:
    | vendor                     | serial_N   | product_N   | category | description | baseStart  | baseEnd    | same | activeStart | activeEnd | address                   |
    |                            | sn_[UNIQUE] | 999         |          |                  | 01/01/2001 | 01/01/2021 |       |             |            | { "address1":"address1" } |
    | IBM                        | sn_[UNIQUE] | www         | Software | test description | 04/04/2004 | 04/04/2024 | false | 07/07/2007  | 07/07/2027 | { "type":"Software", "address1":"addr1", "address2":"addr2", "city":"city", "state":"state", "zip":"zip", "country":"FR" } |
    | Hewlett Packard Enterprise | CZ3542K0YV | 752686R-B21 |          |             | 04/04/2022 | 04/04/2024 |      |             |           | { "address1":"address1" } |

  Scenario: User is able to create asset with attached address
    Given UI: User is logged into system
    When UI: The user creates asset with attached address
    """
    {
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"999",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021"
    }
    """
    Then UI: User waits for success notification '[loc.ASSET.CREATED]'
    And UI: Verify the asset in the table

  Scenario Outline: User is able to check warranty for assets
    Given UI: User is logged into system
    When UI: The user fills asset details
    """
    {
       "vendor":"<vendor>",
       "serialNumber":"<serial_N>",
       "productNumber":"<product_N>"
    }
    """
    And UI: User clicks '[loc.ASSET.WARRANTY]' button
    And UI: Wait for button spinner disappears
    Then UI: Verify that the field '[loc.ASSET.DESCRIPTION]' is not empty
    And UI: Verify that the field '[loc.ASSET.BASE_START]' is not empty
    And UI: Verify that the field '[loc.ASSET.BASE_END]' is not empty
    Examples:
    | vendor                     | serial_N   | product_N   |
    |                            | J11HK4M    | 8871AC1     |
    |                            | S4ATZ901   | 7Y45CTO1WW  |
    |                            | S4ARU249   | 7X06CTO1WW  |
    | Hewlett Packard Enterprise | CZ2426278Y | 736978-425  |
    | Hewlett Packard Enterprise | CZJ445082Z | K8N29A      |
    | Hewlett Packard Enterprise | CZ232405DC | 646676-051  |
    | Hewlett Packard Enterprise | CZ3542K0YV | 752686R-B21 |
    | Hewlett Packard Enterprise | CZJ7142L8R | 861542-425  |

Scenario Outline: User is not able to create invalid asset
  Given UI: User is logged into system
  When UI: The user fills asset details
    """
    {
       "serialNumber":"<serial_N>",
       "productNumber":"<product_N>",
       "baseWarrantyStart":"<baseStart>",
       "baseWarrantyEnd":"<baseEnd>",
       "address":<address>
    }
    """
  Then UI: Verify that button '[loc.COMMON.SAVE]' is disabled
  And UI: Verify that page contains validation error "<validation_message>"
  Examples:
    | serial_N    | product_N | baseStart  | baseEnd    | address                   | validation_message                             |
    |             | 999       | 01/01/2001 | 01/01/2021 | { "address1":"address1" } | [loc.FORM.SERIAL_NO]                           |
    | sn_[UNIQUE] |           | 01/01/2001 | 01/01/2021 | { "address1":"address1" } | [loc.FORM.PRODUCT_NO]                          |
    | sn_[UNIQUE] | 999       |            | 01/01/2021 | { "address1":"address1" } | [loc.FORM.BASE_START]                          |
    | sn_[UNIQUE] | 999       | $          | 01/01/2021 | { "address1":"address1" } | [loc.FORM.DATE_INVALID]                        |
    | sn_[UNIQUE] | 999       | 01/01/2001 |            | { "address1":"address1" } | [loc.FORM.BASE_END]                            |
    | sn_[UNIQUE] | 999       | 01/01/2001 | www        | { "address1":"address1" } | [loc.FORM.START_LESS], [loc.FORM.DATE_INVALID] |
    | sn_[UNIQUE] | 999       | 01/01/2001 | 01/01/2001 | { "address1":"address1" } | [loc.FORM.START_LESS]                         |
    | sn_[UNIQUE] | 999       | 01/01/2001 | 01/01/2021 | { "address1":"" }         | [loc.FORM.ADDRESS_1]                           |

  Scenario Outline: User is able to modify asset
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User updates the asset
    """
    {
       "vendor":"<vendor>",
       "serialNumber":"<serial_N>",
       "productNumber":"<product_N>",
       "category":"<category>",
       "description": "<description>",
       "baseWarrantyStart":"<baseStart>",
       "baseWarrantyEnd":"<baseEnd>",
       "activeWarrantySameAsBase":"<same>",
       "activeWarrantyStart":"<activeStart>",
       "activeWarrantyEnd":"<activeEnd>",
       "address":<address>
    }
    """
    Then UI: User waits for success notification '[loc.ASSET.UPDATED]'
    And UI: Verify the asset in the table
    Examples:
    | vendor                     | serial_N    | product_N   | category | description      | baseStart  | baseEnd    | same  | activeStart | activeEnd  | address                   |
    | IBM                        |             | www         | Software | test description | 04/04/2004 | 04/04/2024 | false | 07/07/2007  | 07/07/2027 | { "type":"Software", "address1":"addr1", "address2":"addr2", "city":"city", "state":"state", "zip":"zip", "country":"FR" } |
    | Hewlett Packard Enterprise | CZ3542K0YV  | 752686R-B21 |          |                  |            |            |       |             |            | { "address1":"address1" } |

  Scenario: User is able to modify asset with attached address
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User updates the asset with attached address
    """
    """
    Then UI: User waits for success notification '[loc.ASSET.UPDATED]'
    And UI: Verify the asset in the table

  Scenario Outline: User is not able to modify asset with invalid details
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User updates the asset form
    """
    {
       "serialNumber":"<serial_N>",
       "productNumber":"<product_N>",
       "baseWarrantyStart":"<baseStart>",
       "baseWarrantyEnd":"<baseEnd>",
       "address":<address>
    }
    """
    Then UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
  And UI: Verify that page contains validation error "<validation_message>"
  Examples:
    | serial_N    | product_N | baseStart  | baseEnd    | address                   | validation_message                             |
    |             | 999       | 01/01/2001 | 01/01/2021 | { "address1":"address1" } | [loc.FORM.SERIAL_NO]                           |
    | sn_[UNIQUE] |           | 01/01/2001 | 01/01/2021 | { "address1":"address1" } | [loc.FORM.PRODUCT_NO]                          |
    | sn_[UNIQUE] | 999       |            | 01/01/2021 | { "address1":"address1" } | [loc.FORM.BASE_START]                          |
    | sn_[UNIQUE] | 999       | $          | 01/01/2021 | { "address1":"address1" } | [loc.FORM.DATE_INVALID]                        |
    | sn_[UNIQUE] | 999       | 01/01/2001 |            | { "address1":"address1" } | [loc.FORM.BASE_END]                            |
    | sn_[UNIQUE] | 999       | 01/01/2001 | www        | { "address1":"address1" } | [loc.FORM.START_LESS], [loc.FORM.DATE_INVALID] |
    | sn_[UNIQUE] | 999       | 01/01/2001 | 01/01/2001 | { "address1":"address1" } | [loc.FORM.START_LESS]                          |
    | sn_[UNIQUE] | 999       | 01/01/2001 | 01/01/2021 | { "address1":"" }         | [loc.FORM.ADDRESS_1]                           |

  Scenario: User is able to delete asset
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User deletes the asset
    Then UI: User waits for success notification '[loc.ASSET.DELETED]'
    And UI: Verify the asset is not in the table

  Scenario Outline: User is able to search for asset
    Given UI: User is logged into system
    And UI: The user creates default asset
    And UI: The user creates asset
    """
    {
       "vendor":"Hewlett Packard Enterprise",
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"www",
       "category":"Software",
       "baseWarrantyStart":"04/04/2004",
       "baseWarrantyEnd":"04/04/2024",
       "activeWarrantySameAsBase":"false",
       "activeWarrantyStart":"07/07/2007",
       "activeWarrantyEnd":"07/07/2027",
       "address":{ "address1":"addr1" }
    }
    """
    When UI: User types '<input>' in the search bar
    Then UI: Verify the table contains only rows with '<result>'
    Examples:
    | input       | result        |
    | $$$         | [loc.COMMON.NO_DATA_FOUND] |
    | sn_         | sn_           |
    | 999         | 999           |
    | len         | len           |
    | hard        | hard          |
    | 04/04/2004  | 04/04/2004    |
    | 04/04/2024  | 04/04/2024    |
    | 07/07/2007  | 07/07/2007    |
    | 07/07/2027  | 07/07/2027    |
    #! this scenrio requires an asset with customer containing '[DEV]', otherwise the test will fail
    #! if the value is changed, the step definition is also must be updated accordingly
    | [DEV]       | [DEV]         |
    #! this scenrio requires an asset with RFQ containing 'EPD', otherwise the test will fail
    #! if the value is changed, the step definition is also must be updated accordingly
    | EPD         | EPD           |

  Scenario: User is able to view asset
    Given UI: User is logged into system
    And UI: The user creates asset with uploaded image
    """
    {
       "vendor":"Hewlett Packard Enterprise",
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"999",
       "category":"Software",
       "description":"test description",
       "baseWarrantyStart":"04/04/2004",
       "baseWarrantyEnd":"04/04/2024",
       "activeWarrantySameAsBase":"false",
       "activeWarrantyStart":"07/07/2007",
       "activeWarrantyEnd":"07/07/2027",
       "address":{ "type":"Software", "address1":"addr1", "address2":"addr2", "city":"city", "state":"state", "zip":"zip", "country":"FR" }
    }
    """
    When UI: User views the asset
    Then UI: Verify the asset on view page
    And UI: Verify the uploaded image on view page

  Scenario: User is able to view asset in new page
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User views the asset in new page
    Then UI: Verify the asset on view page
    And UI: User closes the new page

  Scenario: User is not able to create asset with the same serial number
    Given UI: User is logged into system
    And UI: The user creates asset
    """
    {
       "serialNumber":"sn_not_unique",
       "productNumber":"999",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021",
       "address":{ "address1":"address1" }
    }
    """
    When UI: The user fills asset details
    """
    {
       "serialNumber":"sn_not_unique",
       "productNumber":"999"
    }
    """
    And UI: User clicks '[loc.ASSET.WARRANTY]' button
    Then UI: User waits for error notification '[loc.ASSET.ALREADY_EXISTS]'
    And UI: Verify that page contains validation error "[loc.FORM.SNO_TAKEN]"

  Scenario Outline: User is able so sort the asset table
    Given UI: User is logged into system
    And UI: The user creates asset
    """
    {
       "serialNumber":"sn_111",
       "productNumber":"pn_111",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021",
       "address":{ "address1":"address1" }
    }
    """
    And UI: The user creates asset
    """
    {
       "vendor":"Hewlett Packard Enterprise",
       "serialNumber":"sn_222",
       "productNumber":"pn_222",
       "category":"Software",
       "baseWarrantyStart":"02/02/2002",
       "baseWarrantyEnd":"02/02/2022",
       "address":{ "address1":"address1" }
    }
    """
    And UI: The user creates asset
    """
    {
       "vendor":"IBM",
       "serialNumber":"sn_333",
       "productNumber":"pn_333",
       "baseWarrantyStart":"03/03/2003",
       "baseWarrantyEnd":"03/03/2023",
       "address":{ "address1":"address1" }
    }
    """
    When UI: User sorts table by the column '<column>'
    Then UI: Verify that the table is sorted by '<column>' in ascending order
    When UI: User sorts table by the column '<column>'
  Then UI: Verify that the table is sorted by '<column>' in descending order
  Examples:
    | column                   |
    | [loc.ASSET.SNO]          |
    | [loc.ASSET.PNO]          |
    | [loc.ASSET.VENDOR]       |
    | [loc.ASSET.CATEGORY]     |
    | [loc.ASSET.BASE_START]   |
    | [loc.ASSET.BASE_END]     |
    | [loc.ASSET.ACTIVE_START] |
    | [loc.ASSET.ACTIVE_END]   |
    | [loc.ASSET.CUSTOMER]     |
    | [loc.ASSET.RFQ]          |

  Scenario: User is able to create asset with uploaded image
    Given UI: User is logged into system
    When UI: The user creates asset with uploaded image
    """
    {
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"111",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021",
       "address":{ "address1":"address1" }
    }
    """
    Then UI: Verify the asset has an image

  Scenario: User is able to update asset with an image
    Given UI: User is logged into system
    And UI: The user creates default asset
    When UI: User updates the asset with uploaded image
    """
    """
    Then UI: Verify the asset has an image

  Scenario: User is able to replace an asset image
    Given UI: User is logged into system
    And UI: The user creates asset with uploaded image
    """
    {
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"111",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021",
       "address":{ "address1":"address1" }
    }
    """
    When UI: User updates the asset form
    """
    """
    And Save the current image URL
    And UI: User uploads the image 'australian_asset_image.jpg'
    And UI: User clicks '[loc.COMMON.UPDATE]' button
    Then UI: Verify the image was updated

  Scenario: User is able to remove an image from asset
    Given UI: User is logged into system
    And UI: The user creates asset with uploaded image
    """
    {
       "serialNumber":"sn_[UNIQUE]",
       "productNumber":"111",
       "baseWarrantyStart":"01/01/2001",
       "baseWarrantyEnd":"01/01/2021",
       "address":{ "address1":"address1" }
    }
    """
    When UI: User updates the asset form
    """
    """
    And UI: User clicks '[loc.ASSET.REMOVE]' button
    And UI: User clicks '[loc.COMMON.UPDATE]' button
    Then UI: Verify the asset does not have an image
    