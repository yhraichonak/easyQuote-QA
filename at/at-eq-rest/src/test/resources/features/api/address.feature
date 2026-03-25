@all @address
Feature: Addresses feature

  @severity=critical @ClearTestAddress
  Scenario: User is able to create address
    Given User is logged into system
    And The address has been configured
    """
    {
        "type":"Invoice",
        "is_default":"true",
        "address1":"AT Default Invoice",
        "address2":"Address",
        "city":"Bethesda",
        "state":"Wisconsin",
        "zip":"MD 20814",
        "country":"United Kingdom"
    }
  """
