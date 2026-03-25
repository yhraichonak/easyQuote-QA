@all @discount
Feature: Discount features

  @ClearTestDiscount @severity=critical
  Scenario: User is able to create Promotion discount
    Given User is logged into system
    And The promotion has been configured ignoring existing
    """
    {
      "name":"at_promotion",
      "value":"2",
      "minimum_limit":"100",
      "vendor":"Cisco",
      "country":"United Kingdom"
    }
  """

  @ClearTestDiscount @severity=critical
  Scenario: User is able to create SND discount
    Given User is logged into system
    And The snd promotion has been configured ignoring existing
    """
    {
      "name":"at_snd",
      "value":"2",
      "vendor":"Cisco",
      "country":"United Kingdom"
    }
  """

  @ClearTestDiscount @severity=critical
  Scenario: User is able to create Multi-Year discount
    Given User is logged into system
    And The multi-year promotion has been configured ignoring existing
    """
    {
      "name":"at_multi_year",
      "durations":{"duration":{"duration":"2","value":"2"},"value":{"duration":"2","value":"2"}},
      "vendor":"Cisco",
      "country":"United Kingdom"
    }
  """


  @ClearTestDiscount @severity=critical
  Scenario: User is able to create Multi-Year discount
    Given User is logged into system
    And The prepay promotion has been configured ignoring existing
    """
    {
      "name":"at_prepay",
      "durations":{"duration":{"duration":"2","value":"2"},"value":{"duration":"2","value":"2"}},
      "vendor":"Cisco",
      "country":"United Kingdom"
    }
  """