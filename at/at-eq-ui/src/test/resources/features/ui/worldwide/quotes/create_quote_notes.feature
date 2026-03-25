@all @ClearTestWWQuote @ClearTestOpportunity @ww_quote_notes @clearTestDiscount @ClearTestData @ww @localized

Feature: Ability to create worldwide quotes - Notes

  Background:
    Given Worldwide quote is created form opportunity from file 'parallel/Opportunities-[INDEX].xlsx'
    And UI: User is logged into system
    When UI: User opens Assets Creation quote page

  Scenario: User is able to create quote note
    When UI: The user creates note 'test_note'
    And UI: User waits for success notification '[loc.NOTE.NOTE_CREATED]'
     Then UI: User verifies that note 'test_note' appeared on data table with attributes
    """
    {
     "[loc.NOTE.CREATED]":"[TODAY.MM/dd/yyyy]"
    }
    """

  Scenario: User is able to delete quote note
    When UI: The user creates note 'test_note'
    And UI: User deletes note 'test_note'
    And UI: User waits for success notification '[loc.NOTE.NOTE_DELETED]'
    And UI: wait for spinner disappears
    Then UI: User verifies that note 'test_note' disappeared from data table

  Scenario: User is able to update quote note
    When UI: The user creates note 'test_note'
    And UI: The user updates note "test_note" to "test_note_updated"
    And UI: User waits for success notification '[loc.NOTE.NOTE_UPDATED]'
    And UI: wait for spinner disappears
    Then UI: User verifies that note 'test_note_updated' appeared on data table

  Scenario: User is able to search quote notes
    When UI: The user creates note 'at_test_note'
    And UI: User waits for success notification
    And UI: wait for spinner disappears
    When UI: User searches for note by query 'at_test_note'
    Then UI: User verifies that note 'at_test_note' exists on data table with attributes
   """
     {"[loc.NOTE.CREATED]":"[TODAY.MM/dd/yyyy]"}
    """
    When UI: User searches for note by query 'nonexistent'
    Then UI: User verifies that data table is empty

