@all @upload @ClearTestOpportunity @ww @localized
Feature: Ability to upload data from Pipeliner

  @severity=critical @ClearTestData
  Scenario: User is able to bulk upload data from pipeliner
    Given  UI: User is logged into system
    When UI: User opens Pipeliner Data page
    And UI: User clicks '[loc.OPP.UPLOAD_BULK_BUTTON]' button
    And UI: User uploads 'AccountAT.xlsx' for Accounts, 'Contacts.xlsx' for Contacts and 'parallel/Opportunities-[INDEX].xlsx' for Opportunities
    And UI: User accepts uploaded pipeliner data
    And UI: User waits for success notification 'Opportunities are successfully imported.'
    Then UI: User verifies that opportunity 'at_opp_[INDEX]' appeared on data table with attributes
    """
    {
      "[loc.OPP.TH_OPP_VALUE]": "£ 0.00",
      "[loc.OPP.TH_TYPE]": "Pack",
      "[loc.OPP.TH_CLOSING_DATE]": "8/31/2022",
      "[loc.OPP.TH_ACCOUNT_MANAGER]": "Yauheni Hraichonak",
      "[loc.OPP.TH_OPP_NAME]": "at_opp_[INDEX]",
      "[loc.OPP.TH_STAGE]": "Preparation",
      "[loc.OPP.TH_CREATED]": "[TODAY.MM/dd/yyyy]"
    }
    """
    When UI: User opens the opportunity update page
    Then UI: User verify that the opportunity field 'Primary Account Name' has value 'AT Company [INDEX]'
    And UI: User verify that the opportunity field 'Primary Account Contact' has value '.*AT Lastname.* '
    #
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.NATURE_OF_SERVICE]' has text 'TPM'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.REN_MONTH]' has text '07_Jul'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.REN_YEAR]' has text '2021'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.OPPORTUNITY_NAME]' has value 'at_opp_[INDEX]'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.HARDWARE_STATUS]' has text 'Installed Hardware'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.REGION]' has text 'UKI'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.START_DATE]' has value '01/08/2021'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.END_DATE]' has value '31/08/2022'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.TYPE]' has text 'Pack'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.VALUE]' has value '0'
    And UI: User verify that the opportunity field 'contains:[loc.WW_EXTRA.PURCHASE_PRICE]' has value '0'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.LIST_PRICE]' has value '0'
    #
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.ACCOUNT_MANAGER]' has text 'Yauheni Hraichonak'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.LIST_PRICE]' has value '31/07/2021'
    And UI: User verify that the opportunity field '[loc.WW_EXTRA.SALES_UNIT]' has text 'Worldwide'
    And UI: User verify that the opportunity has distributor
    """
    {
      "[loc.OPP.SUPPLIER.COUNTRY]": "UK",
      "[loc.OPP.SUPPLIER.SUPPLIER]": "Orion",
      "[loc.OPP.SUPPLIER.CONTACT]": "John Bricknell, Solid Systems",
      "[loc.OPP.SUPPLIER.EMAIL]": "john.bricknell@solid-global.com"
    }
    """