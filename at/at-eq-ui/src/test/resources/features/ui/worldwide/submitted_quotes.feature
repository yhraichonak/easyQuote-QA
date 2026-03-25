@all @submitted_quotes @ClearTestOpportunity @ClearTestWWQuote @ww @localized
Feature: Ability to operate with Submitted Quotes

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Opportunity quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User refreshes the page
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Quote Setup quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Creation quote page is loaded
    And UI: User clear assets
    And UI: User clicks Add Asset button
    And UI: User creates asset with attributes
    """
    {  "vendor":"CIS - Cisco", "serialNumber":"serial[UNIQUE]", "sku":"sku[UNIQUE]", "productName":"System x3650 M4", "expiry":"09/08/2022",
        "serviceLevel":"service", "serviceSku":"service sku", "listPrice":"1000.0000", "buyPrice":"1000", "buyCurrency":"USD - US Dollar",
        "margin":"0", "exchangeMargin":"0", "country":"US - United States", "machineAddress":"AT Company [INDEX] hardware address, Address, Bethesda, GB, MD 20814"}
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Assets Review quote page is loaded
    And UI: User accepts selected assets
    And UI: User waits until Margin & Tax quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Discount quote page is loaded
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Preview quote page is loaded
    And UI: User remembers quote number
    And UI: User clicks '[loc.WW.BUTTON.SUBMIT]' button
    And UI: User waits until Complete quote page is loaded
    When UI: User submit quote with closing date '12/10/2023' and notes 'Custom additional notes'
    Then UI: User waits for success notification '[loc.WW.CONTRACT.SUBMIT.SUBMIT_SUCCESS]'
    And UI: User waits until Submitted Quotes quote page is loaded

  Scenario: User is able to create sales order for submitted quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.CREATE_SALES_ORDER]' button for the submitted quote in the table
     Then UI: User waits until Create Order quote page is loaded

  Scenario: User is able to download submitted quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.DOWNLOAD_QUOTE]' button for the submitted quote in the table
    And UI: User verifies that the submitted quote downloaded

  Scenario: User is able to view submitted quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_QUOTE]' button for the submitted quote in the table
    And UI: User verifies that the submitted quote page opened

  Scenario: User is able to view submitted quote opportunity
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_OPPORTUNITY]' button for the submitted quote in the table
    And UI: User verifies that the opportunity "at_opp_[INDEX]" details page opened

  Scenario: User is able to undo submission of the quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.UNDO]' button for the submitted quote in the table
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits until Drafted Quotes quote page is loaded
    Then UI: User verifies that the submitted quote is present in the table

  Scenario: User is able to undo submission of the quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.UNDO]' button for the submitted quote in the table
    And UI: User clicks '[loc.COMMON.NO]' button
    Then UI: User verifies that the submitted quote is present in the table

  Scenario: User is able to view submitted quote in new window
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.VIEW_TAB]' button for the submitted quote in the table
    And UI: User switches to the new tab
    And UI: User verifies that the submitted quote page opened

  Scenario: User is able to view company
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_COMPANY]' button for the submitted quote in the table
    And UI: User switches to the new tab
    And UI: User verifies that the company "Europlus Direct" details page opened

  Scenario: User is able to view primary account
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_PRIMARY_ACCOUNT]' button for the submitted quote in the table
    And UI: User switches to the new tab
    And UI: User verifies that the company "AT Company [INDEX]" details page opened

  Scenario: User is able to view opportunity in new tab
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.VIEW_OPPORTUNITY_TAB]' button for the submitted quote in the table
    And UI: User switches to the new tab
    And UI: User verifies that the opportunity "at_opp_[INDEX]" details page opened

  Scenario: User is able to copy submitted quote
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.QUOTE.LIST.COPY_QUOTE]' button for the submitted quote in the table
    And UI: User waits for success notification '[loc.WW.COPIED]'
    And UI: User opens the Drafted Worldwide Quotes page
    Then UI: User verifies that item 'AT Company [INDEX]' appeared on data table

  Scenario: User is able to mark quote as dead
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.DEAD]' button for the submitted quote in the table
    And UI: User confirms dead quote  with '[loc.DEAD_EXTRA.DECOMMISSIONED]' reason
    And UI: User waits for success notification '[loc.WW.DEAD]'
    And UI: User opens the Dead Submitted  Quotes page
    Then UI: User verifies that item 'AT Company [INDEX]' exists on data table with attributes
  """
  {"[loc.WW.TABLE.REASON]":"[loc.DEAD_EXTRA.DECOMMISSIONED]"}
  """

  Scenario: User is able to show submitted quote history
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.QUOTE_HISTORY]' button for the submitted quote in the table
    And UI: User waits until Quote History quote page is loaded
    And UI: User verifies that the submitted quote quote history page opened

  Scenario: User is able to show submitted opportunity history
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User clicks '[loc.WW.BUTTON.OPPORTUNITY_HISTORY]' button for the submitted quote in the table
    And UI: User waits until Opportunity History quote page is loaded
    And UI: User verifies that the submitted quote opportunity history page opened
