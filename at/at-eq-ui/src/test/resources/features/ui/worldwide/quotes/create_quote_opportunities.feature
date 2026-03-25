@all @upload @ww_quote_opportunity @ww
@ClearTestWWQuote @ClearTestOpportunity @localized
Feature: Ability to create worldwide quotes - Opportunity Step

  @severity=critical
  Scenario Outline:  Primary Account - user is able to change account to existing account
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes customer to '<account_name>'
    Then UI: User verify that the opportunity field 'Primary Account Name' has value '<account_name>'
    Examples:
      | account_name      |
      | AT Company [INDEX] |

  @severity=critical @ClearTestCompany @ClearTestContact @ClearTestAddress
  Scenario Outline: Primary Account - user is able to change account to new account
    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"<account_name> invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"<account_name> hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "<account_name>_contact@mail.com"}
    """
    And  UI: User is logged into system
    And The company has been configured ignoring existing
    """
    {   "type":"External", "name":"<account_name>", "category":"End User", "vat":"[UNIQUE]", "vat_type":"VAT Number",
        "email": "hardware@mail.com", "source": "S4", "vendor": "Cisco",
        "addresses": "<account_name> invoice address,<account_name> hardware address", "contacts": "<account_name>_contact@mail.com" }
     """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes customer to '<account_name>'
    Then UI: User verify that the opportunity field 'Primary Account Name' has value '<account_name>'
#    And UI: User verifies that the opportunity field 'Primary Account Name' has no errors
    Examples:
      | account_name            |
      | at_company_edit_1 |

  @severity=critical
  @ClearTestCompany @ClearTestContact @ClearTestAddress
  Scenario Outline: Primary Account - user is able to update and select account
    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"<account_name> invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"<account_name> hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "<account_name>_contact@mail.com"}
    """
    And  UI: User is logged into system
    And The company has been configured ignoring existing
    """
    {   "type":"External", "name":"<account_name>", "category":"End User", "vat":"[UNIQUE]", "vat_type":"VAT Number",
        "email": "hardware@mail.com", "source": "S4", "vendor": "Cisco",
        "addresses": "<account_name> invoice address,<account_name> hardware address", "contacts": "<account_name>_contact@mail.com" }
  """
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes customer to '<account_name>'
    And UI: User updates and selects customer attributes
    """
    { "email": "<new_email>"}
    """
    Then UI: User verify that the opportunity field 'Primary Account Name' has value '<new_email>'
    And UI: User verifies that the opportunity field 'Primary Account Name' has no errors
    Examples:
      | new_email         |account_name|
      | new_email@mail.com|  upd_sel_acc_[INDEX]|

  @severity=critical
  Scenario Outline: Primary Account - user is able to update account without select
    Given UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes customer to 'AT Company [INDEX]'
    And UI: User updates customer attributes
    """
    { "email": "<new_email>"}
    """
    And UI: User refreshes the page
    Then UI: The customer email is updated
    Examples:
      | new_email                   |
      | new_email_[UNIQUE]@mail.com |

  Scenario Outline: Primary Account - user is not able to edit account with empty contacts list

    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"account_name invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"account_name hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "account_name_contact@mail.com"}
    """
    When  UI: User is logged into system
    And The company has been configured ignoring existing
    """
    {   "type":"External", "name":"AT Edit Company [INDEX]", "category":"End User", "vat":"[UNIQUE]", "vat_type":"VAT Number",
        "email": "hardware@mail.com", "source": "S4","vendor": "Cisco",
        "addresses": "account_name invoice address,account_name hardware address", "contacts": "account_name_contact@mail.com"}
     """
    Given Worldwide quote opportunity is prepared
    And UI: User opens Pipeliner Data page
    And  UI: User opens the Create Quote page
   And UI: User changes customer to 'AT Edit Company [INDEX]'
    And UI: User tries to update customer attributes
    """
    <update>
    """
    Then UI: Verify that Contacts table contains validation error "<error>"
#    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
#    And UI: Verify that button 'Update & Select' is disabled
  Examples:
    | update            | error                                                               |
    | { "contacts": []} | [loc.COMPANY.FORM.VALIDATION.HARDWARE_OR_SOFTWARE_CONTACT_REQUIRED] |

  Scenario Outline: Primary Account - user is not able to edit account with empty addresses list

    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"account_name invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"account_name hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "account_name_contact@mail.com"}
    """
    When  UI: User is logged into system
    And The company has been configured ignoring existing
    """
    {   "type":"External", "name":"AT Edit Company [INDEX]", "category":"End User", "vat":"[UNIQUE]", "vat_type":"VAT Number",
        "email": "hardware@mail.com", "source": "S4", "vendor": "Cisco", "vendor": "Cisco",
        "addresses": "account_name invoice address,account_name hardware address", "contacts": "account_name_contact@mail.com"}
     """
    Given Worldwide quote opportunity is prepared

    And UI: User opens Pipeliner Data page
    And  UI: User opens the Create Quote page
    And UI: User changes customer to 'AT Edit Company [INDEX]'
    And UI: User tries to update customer attributes
    """
    <update>
    """
    Then UI: Verify that Addresses table contains validation error "<error>"
#    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
#    And UI: Verify that button 'Update & Select' is disabled
    Examples:
      | update             | error                                                     |
      | { "addresses": []} | Invoice address is required. |

  @severity=critical
  @ClearTestContact
  Scenario Outline: Primary Account Contact - user is not able to select primary another contact from another account
    Given The contact has been configured ignoring existing
    """
    {
        "contactType":"Hardware",
        "default":"true",
        "verified":"true",
        "firstName":"AT Default Invoice",
        "lastName":"Lastname",
        "email": "<contact_name>_alt_contact@mail.com"
    }
  """
    And  UI: User is logged into system
    And The contact is added to company 'AT Company [INDEX]'
    Given Worldwide quote is prepared
    When UI: User opens 'Opportunity' quote page
    Then UI: User cannot change Primary Account Contact to '<contact_name>_alt_contact@mail.com'
    Examples:
      | contact_name            |
      | at_company_edit_contact |

  @severity=critical @ClearTestContact
  Scenario Outline: Primary Account Contact - user is able to edit primary account contact

    Given The address has been configured ignoring existing
    """
    {  "type":"Invoice", "is_default":"true", "address1":"account_name invoice address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin","zip":"MD 20814", "country":"United Kingdom" }
    """
    And The address has been configured ignoring existing
    """
    {   "type":"Hardware", "is_default":"true", "address1":"account_name hardware address", "address2":"Address",
        "city":"Bethesda", "state":"Wisconsin", "zip":"MD 20814", "country":"United Kingdom" }
    """
    And The contact has been configured ignoring existing
    """
    {  "contactType":"Hardware", "default":"true", "verified":"true", "firstName":"AT Default Invoice",
       "lastName":"Lastname", "email": "account_name_contact@mail.com"}
    """
    Given  UI: User is logged into system
    And The company has been configured ignoring existing
    """
    {   "type":"External", "name":"AT Edit Company [INDEX]", "category":"End User", "vat":"[UNIQUE]", "vat_type":"VAT Number",
        "email": "hardware@mail.com", "source": "S4", "vendor": "Cisco","sales_unit_id":"9e9ea3fc-e532-49f9-8b2b-e8bde016e149", "vendor": "Cisco",
        "addresses": "account_name invoice address,account_name hardware address", "contacts": "account_name_contact@gmail.com"}
     """

    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes customer to 'AT Edit Company [INDEX]'
    And UI: User changes Primary Account Contact to 'gmail.com'
    And UI: User updates primary account contact with attributes
    """
    <update>
    """
    Then UI: The contact email is updated
    Examples:
      | update                          |
      | { "email": "[UNIQUE]@gmail.com"} |

  @ClearTestContact
  Scenario Outline: Primary Account Contact - user is not able to edit primary account contact with empty email
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User tries to update primary account contact with attributes
    """
    <update>
    """
    Then UI: Verify that "[loc.CONTACT.UPDATE]" dialog contains validation error "<error>"
    And UI: Verify that button '[loc.COMMON.UPDATE]' is disabled
    And UI: Verify that button '[loc.CONTACT.UPDATE_SELECT]' is disabled

    Examples:
      | update             | error                  |
      | { "email": ""}     |  [loc.COMMON.REQUIRED_FIELD]     |
      | { "firstName": ""} | [loc.COMMON.REQUIRED_FIELD] |
      | { "lastName": ""}  | [loc.COMMON.REQUIRED_FIELD] |

  @severity=critical
  Scenario: General Info - user is able to edit opportunity info
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User tries to update quote opportunity with attributes
    """
    {
      "nature_of_service": "Dell Service",
      "renewal_month": "08_Aug",
      "renewal_year": 2022,
      "customer_status": "30 Days",
      "project_name": "at_opp_[INDEX]",
      "end_user_name": "End User",
      "hardware_status": "Installed Hardware",
      "region_name": "UKI",
      "opportunity_start_date": "01/08/2021",
      "is_opportunity_start_date_assumed": true,
      "opportunity_end_date": "01/010/2022",
      "is_opportunity_end_date_assumed": true,
      "opportunity_amount": "23",
      "opportunity_amount_currency_code": "GBP",
      "purchase_price": "23",
      "purchase_price_currency_code": "GBP",
      "list_price": "23",
      "list_price_currency_code": "GBP",
      "margin_value": "3",
      "opportunity_closing_date": "01/01/2022",
      "campaign_name": "General",
      "service_level_agreement_id": "sla",
      "sale_unit_name": "Worldwide",
      "notes": "Some notes",
      "competition_name": "competition",
      "expected_order_date": "08/09/2021",
      "drop_in": "Required",
      "lead_source_name": "1 - Vendor Renewal",
      "estimated_upsell_amount": "12",
      "estimated_upsell_amount_currency_code": "USD - US Dollar",
      "remarks": "Some notes",
      "has_higher_sla": false,
      "has_additional_hardware": true,
      "is_multi_year": true,
      "has_service_credits": true
    }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: wait for spinner disappears
    And UI: User clicks '[loc.COMMON.BACK]' button
   And UI: User verifies the quote opportunity attributes
    """
    {
      "nature_of_service": "Dell Service",
      "renewal_month": "08_Aug",
      "renewal_year": 2022,
      "customer_status": "30 Days",
      "project_name": "at_opp_[INDEX]",
      "end_user_name": "End User",
      "hardware_status": "Installed Hardware",
      "region_name": "UKI",
      "opportunity_start_date": "01/08/2021",
      "is_opportunity_start_date_assumed": true,
      "opportunity_end_date": "01/01/2022",
      "is_opportunity_end_date_assumed": true,
      "opportunity_closing_date": "01/01/2022",
      "campaign_name": "General",
      "service_level_agreement_id": "sla",
      "sale_unit_name": "Worldwide",
      "notes": "Some notes",
      "competition_name": "competition",
      "expected_order_date": "08/09/2021",
      "drop_in": "Required",
      "lead_source_name": "1 - Vendor Renewal",
      "estimated_upsell_amount": "12",
      "estimated_upsell_amount_currency_code": "USD - US Dollar",
      "remarks": "Some notes",
      "has_higher_sla": false,
      "has_additional_hardware": true,
      "is_multi_year": true,
      "has_service_credits": true
    }
    """

  Scenario: General Info - user is not able to edit opportunity info with negative data
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User tries to update quote opportunity with attributes
    """
    {"opportunity_amount": "" }
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    Then UI: User waits for error notification 'The opportunity amount must be a number.'

  Scenario Outline: General Info - user is not able to edit opportunity info with negative data
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User tries to update quote opportunity with attributes
    """
    <details>
    """
    Then UI: Verify that page contains validation error "<error>"
    Examples:
      | details                                                                        | error                              |
      | {"opportunity_amount": "blah" }                                                | [loc.COMMON.NUMERIC_REQUIRED]      |
      | {"opportunity_start_date": "" }                                                | [loc.COMMON.REQUIRED_FIELD]        |
      | {"opportunity_end_date": "" }                                                  | [loc.COMMON.REQUIRED_FIELD]        |
      | {"opportunity_start_date": "01/08/2021", "opportunity_end_date":"01/01/2020" } | [loc.OPP.FORM.VALIDATION.DATE_COMPARE] |

  Scenario: General Info - user is able to update supplier
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User updates quote opportunity with attributes
    """
    {"suppliers":[{"Country":"Austria", "Supplier":"Tech Data", "Contact Name":"QA Automation", "Email Address":"automation@mail.com"}]}
    """
    And UI: User refreshes the page
    And UI: User verifies the quote opportunity attributes
    """
        {"suppliers":[{"Country":"Austria", "Supplier":"Tech Data", "Contact Name":"QA Automation", "Email Address":"automation@mail.com"}]}
    """

  Scenario: General Info - user is not able to save opportunity without supplier
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-QA-[INDEX].xlsx'
    When UI: User opens the Create Quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User tries to update quote opportunity with attributes
    """
    {"suppliers":[]}
    """
    Then UI: Verify that page contains validation error "[loc.OPP.FORM.VALIDATION.SUPPLIER]"
