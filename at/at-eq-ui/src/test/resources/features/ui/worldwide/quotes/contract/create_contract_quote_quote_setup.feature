@all @contractquote @ClearTestOpportunityForSuite
@ClearTestWWQuote @ClearTestOpportunity @ClearTestContact @multisuppliers @ww @localized
Feature: Ability to create worldwide contract quotes - Quote Setup Step

  Scenario: User is able to fill quote setup form
    Given Worldwide contract quote is prepared
    And UI: User is logged into system
    And UI: User opens 'Contract Opportunity' quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
    And UI: User updates quote opportunity with attributes
    """
    {"suppliers":[{"Country":"USA", "Supplier":"Arrow"}]}
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User changes contract quotes attributes
    """
    {
     "company":"Europlus Direct",
     "quote_expiry":"22/20/2022",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"
    }
    """
    And UI: User changes contract quotes supplier 'Arrow' attributes
    """
      {"vendors":"Cisco",
        "country":"US - United States",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"}
    """
    When UI: User selects contract quotes supplier 'Arrow' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Arrow' contacts 'AT'
   And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
   Then UI: User waits for success notification
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping quote page is loaded
    And UI: User clicks '[loc.COMMON.BACK]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User verifies contract quotes attributes
    """
    {"company":"Europlus Direct",
     "quote_expiry":"22/20/2022",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"}
    """
    And UI: User verifies contract quotes supplier 'Arrow' attributes
    """
      {"vendors":"Cisco",
        "country":"US - United States",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000.00",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2022"
        }
    """

  Scenario: User is able to fill quote setup form with multiple suppliers
    Given Worldwide contract quote is prepared from file 'testdata/parallel/Opportunities-contract-multisuppliers-[INDEX].xlsx'
    And UI: User is logged into system
    And UI: User opens 'Contract Opportunity' quote page
    And UI: User changes End customer to 'AT Company [INDEX]'
    And UI: User changes Primary Account Contact to 'mail.com'
  And UI: User updates quote opportunity with attributes
    """
    {"suppliers":[{"Country":"USA", "Supplier":"Arrow"}]}
    """
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User changes contract quotes attributes
    """
    {
     "company":"Europlus Direct",
     "quote_expiry":"22/20/2023",
     "quote_currency":"USD - US Dollar",
     "payment_terms":"Credit"
    }
    """
    And UI: User changes contract quotes supplier 'Arrow' attributes
    """
      {"vendors":"Cisco",
        "country":"US - United States",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2023"}
    """
    And UI: User changes contract quotes supplier 'Orion' attributes
    """
      {"vendors":"Lenovo",
        "country":"GB - United Kingdom",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2023"}
    """
    When UI: User selects contract quotes supplier 'Arrow' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    When UI: User selects contract quotes supplier 'Orion' addresses 'AT Company [INDEX] hardware address,AT Company [INDEX] invoice address'
    And UI: User clicks '[loc.CONTRACT.GO.IMPORT]' button
    Then UI: User waits for success notification
    And UI: User clicks '[loc.COMMON.NEXT]' button
    And UI: User waits until Mapping quote page is loaded
    And UI: User clicks '[loc.COMMON.BACK]' button
    And UI: User waits until Contract Quote Setup quote page is loaded
    And UI: User verifies contract quotes supplier 'Orion' attributes
    """
       {"vendors":"Lenovo",
        "country":"GB - United Kingdom",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2023"
        }
    """
    And UI: User verifies contract quotes supplier 'Arrow' attributes
    """
      {"vendors":"Cisco",
        "country":"US - United States",
        "quote_currency":"USD - US Dollar",
        "distribution_currency":"USD - US Dollar",
        "distributor_file":"DistributorFile_Euriplus_CocaCola.pdf",
        "buy_price":"1000",
        "buy_currency":"USD - US Dollar",
        "distribution_expiry_date":"24/12/2023"}
    """