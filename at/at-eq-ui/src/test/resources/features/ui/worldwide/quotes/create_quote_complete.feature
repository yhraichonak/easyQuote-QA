@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_complete @ClearTestData @ww @localized
Feature: Ability to create worldwide quotes - Complete Step

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Opportunity quote page
    And UI: User changes customer to 'AT Company [INDEX]'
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
    And UI: User clicks '[loc.QUOTE.PREVIEW.SUBMIT]' button
    And UI: User waits until Complete quote page is loaded

   Scenario: User is able to submit contract quote with custom closing date and notes
     When UI: User submit quote with closing date '12/10/2022' and notes 'Custom additional notes'
     Then UI: User waits for success notification '[loc.QUOTE.SUBMIT.SUCCESS]'
     And UI: User waits until Submitted Quotes quote page is loaded
     Then UI: User verifies that the submitted quote is present in the table

  Scenario: User is able to submit and download quote
    When UI: User submit and download quote with closing date '12/10/2022' and notes 'Custom additional notes'
    Then UI: User waits for success notification '[loc.QUOTE.SUBMIT.SUCCESS]'
    And UI: User waits until Submitted Quotes quote page is loaded
    Then UI: User verifies that the submitted quote is present in the table
    And UI: User verifies that the submitted quote downloaded