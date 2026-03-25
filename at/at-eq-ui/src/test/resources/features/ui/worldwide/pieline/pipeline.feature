@all @pipeliner @ClearTestOpportunity @ww
Feature: Ability to operate WW opportunities from Pipeliner view Quotes

  Scenario Outline: User is able to see opportunities details on pipeline
    Given  UI: User is logged into system
    And UI: User uploads an opportunity 'at_opp_[INDEX]' only from file 'parallel/Opportunities-For-Pipeline-[INDEX].xlsx'
    And UI: User sets the opportunity stage to '<stage>'
    And UI: User opens WW Opportunities Pipeline page
    Then UI: User verifies opportunity "at_opp_[INDEX]" is present in the pipeline under column "<stage>" with value "£ 1 K" and rank "50%"
    Examples:
      | stage                |
      | Preparation          |
      | Special_Bid_Required |
      | Quote_Ready          |
      | Customer_Contact     |
      | Cust_Order_Ok        |
      | PO_Placed            |
      | Processed_in_MC      |
      | Closed               |
      | Proforma_Ordered     |

  Scenario: User is able to Sync data on pipeline
    Given  UI: User is logged into system
    And UI: User opens WW Opportunities Pipeline page
    When UI: User clicks '[loc.OPP.SYNC_BUTTON_TEXT]' button
    And UI: User clicks '[loc.COMMON.YES]' button
    And UI: User waits for success notification '[loc.COMPANY.SYNC_IN_PROGRESS]'
    Then UI: User waits for success notification '[loc.COMPANY.SYNC_COMPLETED]' with 30 seconds timeout
