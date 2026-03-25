@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_quote_setup @ww
Feature: Ability to create worldwide quotes - Quote Setup Step

  @severity=critical
  Scenario Outline: User is able select company
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And  UI: User is logged into system
    And UI: User opens 'Quote Setup' quote page
    And UI: User changes company to '<company_name>'
    Then UI: Verify that page doesn't contain validation error "Company field is required"
    When UI: User saves stage '[loc.WW.PACK.GO.SETUP]'
    Then UI: User waits for success notification '[loc.WW.PACK.SETUP.SUCCESS]'
    And UI: User refreshes the page
    And UI: User verifies that company is '<company_name>'
    Examples:
      | company_name          |
      | Support Warehouse LTD |

  @severity=critical
  Scenario Outline: User is able select quote template
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And  UI: User is logged into system
    And UI: User opens 'Quote Setup' quote page
    And UI: User changes company to '<company_name>'
    And UI: User changes quote template to '<quote_template>'
    And UI: User saves stage '[loc.WW.PACK.GO.SETUP]'
    Then UI: User waits for success notification '[loc.WW.PACK.SETUP.SUCCESS]'
    When UI: User refreshes the page
    And UI: User verifies that quote template is '<quote_template>'
    Examples:
      | company_name          | quote_template    |
      | Support Warehouse LTD | at_quote_template |

  @severity=critical
  Scenario: User is able modify quote settings
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And  UI: User is logged into system
    And UI: User opens 'Quote Setup' quote page
    And UI: User changes quotes attributes
    """
    {
     "company":"Support Warehouse LTD",
     "quote_expiry":"22/20/2022",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"
    }
    """
    And UI: User saves stage '[loc.WW.PACK.GO.SETUP]'
    Then UI: User waits for success notification '[loc.WW.PACK.SETUP.SUCCESS]'
    When UI: User refreshes the page
    And UI: User verifies quotes attributes
    """
    {
     "company":"Support Warehouse LTD",
     "quote_expiry":"22/20/2022",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"
    }
    """

  @severity=critical
  Scenario: User is not able modify quote settings with invalid quote expiration date
    And Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    Given  UI: User is logged into system
    And UI: User opens 'Quote Setup' quote page
    And UI: User changes quotes attributes
    """
    {   "company":"Support Warehouse LTD", "quote_expiry_date":"blah"}
    """
    Then UI: Verify that page contains validation error "[loc.FORM.QUOTE_EXPIRY]"
    And UI: User verifies quotes attributes
    """
    {"quote_expiry":"Invalid date"}
    """

#  Scenario: User is not able modify quote settings with empty addresses
#    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
#    And  UI: User is logged into system
#    And UI: User opens 'Quote Setup' quote page
#    And UI: User changes quotes attributes
#    """
#    {  "company":"Support Warehouse LTD", "addresses":[]}
#    """
#    Then UI: Verify that Addresses table contains validation error "Invoice, Hardware and/or Software addresses are required."
#    And UI: Verify that button 'Save stage' is disabled
#
#
#  Scenario: User is not able modify quote settings with empty contacts
#    Given Worldwide quote is created form opportunity from file 'Opportunities-For-QA2.xlsx'
#    Given  UI: User is logged into system
#    And UI: User opens 'Quote Setup' quote page
#    And UI: User changes quotes attributes
#    """
#    {  "company":"Support Warehouse LTD", "contacts":[]}
#    """
#    Then UI: Verify that Contacts table contains validation error "Software and/or Hardware contacts are required."
#    And UI: Verify that button 'Save stage' is disabled
#
#  @ClearTestAddress @ClearTestContact  @ClearTestCampaign
#  Scenario Outline: User is able to add contact items
#    Given Worldwide quote is prepared
#    And UI: User is logged into system
#    And The contact has been configured ignoring existing
#    """
#    {   "contactType":"Hardware","default":"false", "verified":"true","firstName":"AT Default Invoice",
#         "lastName":"Lastname", "email": "<contact_name>_alt_contact@mail.ru"}
#  """
#    And The contact is added to customer '<company_name>'
#    And The address has been configured ignoring existing
#    """
#    {  "type":"Hardware", "is_default":"false", "address1":"<contact_name> hardware address", "address2":"Address",
#        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom"}
#  """
#    And The address is added to customer '<company_name>'
#    When UI: User opens 'Quote Setup' quote page
#    And UI: User changes quotes attributes
#    """
#    {  "contacts":"<contact_name>_alt_contact@mail.ru","addresses":"<contact_name> hardware address"}
#    """
#    And UI: User saves stage 'Quote Setup'
#    Then UI: User waits for success notification 'Quote setup is successfully done.'
#    And UI: User refreshes the page
#    And UI: User verifies quotes attributes
#    """
#    <object_details>
#    """
#    Examples:
#      | company_name        | contact_name            | object_details                                               |
#      | AT Company [INDEX] | at_company_edit_contact | {  "contacts":"at_company_edit_contact_alt_contact@mail.ru"} |
#      | AT Company [INDEX] | at_company_edit_contact | {  "addresses":"at_company_edit_contact hardware address"}   |
