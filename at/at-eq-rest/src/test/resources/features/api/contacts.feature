@all @address
Feature: Contacts features

  @ClearTestContact @severity=critical
  Scenario: User is able to create contact
    Given User is logged into system
    And The contact has been configured
    """
    {
        "contactType":"Invoice",
        "default":"true",
        "verified":"true",
        "firstName":"AT Default Invoice",
        "lastName":"Lastname",
        "email": "hardware@mail.com"
    }
  """