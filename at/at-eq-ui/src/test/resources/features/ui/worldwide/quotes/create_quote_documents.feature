@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_attachment @clearTestDiscount @ClearTestData @ww
@localized
Feature: Ability to create worldwide quotes - Documents

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page

  Scenario Outline: User is able to create quote document
    Given UI: The user creates document '<documentType>' from file 'testdata/Contacts.xlsx'
    When UI: User waits for success notification
    Then UI: User verifies that document 'Contacts.xlsx' appeared on data table with attributes
    """
    { "[loc.DOC.TYPE]":"<documentType>", "[loc.DOC.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """
    Examples:
      | documentType             |
      | Maintenance Contract     |
      | Distribution Quotation   |
      | Email                    |
      | Proof of delivery        |
      | Customer Purchase Order |
      | Image                    |
      | Pipeliner Document       |

  Scenario: User is able to delete quote document
    Given UI: The user creates document 'Maintenance Contract' from file 'testdata/Contacts.xlsx'
    When UI: User waits for success notification '[loc.DOC.DOC_CREATED]'
    And UI: User deletes attachment 'Contacts.xlsx'
    And UI: User waits for success notification '[loc.DOC.DOC_DELETED]'
    And UI: wait for spinner disappears
    Then UI: User verifies that document 'Contacts.xlsx' disappeared from data table

  Scenario: User is able to download quote document
    Given UI: The user creates document 'Maintenance Contract' from file 'testdata/Contacts.xlsx'
    When UI: User waits for success notification '[loc.DOC.DOC_CREATED]'
    And UI: The user downloads document "Maintenance Contract"
    Then verify that downloaded file equals to "testdata/Contacts.xlsx" file

  Scenario: User is able to search quote documents
    Given UI: The user creates document 'Maintenance Contract' from file 'testdata/Contacts.xlsx'
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    When UI: User searches for document by query 'Contacts'
    Then UI: User verifies that document 'Contacts.xlsx' appeared on data table with attributes
    """
    { "[loc.DOC.TYPE]":"Maintenance Contract", "[loc.DOC.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """
    When UI: User searches for document by query 'nonexistent'
    Then UI: User verifies that data table is empty