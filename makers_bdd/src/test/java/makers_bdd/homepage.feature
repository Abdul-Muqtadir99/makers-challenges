Feature: Homepage

  Scenario Outline: Can access the bottom links page from the homepage
    Given I am on the Makers homepage
    When I click the '<bottom_link>' link
    Then I should be on the '<title>' page
    Examples:
      | bottom_link     | title                                   |
      | FAQ             | Help Center                             |
      | Academy         | Our Academy                             |
      | Apprenticeships | Makers Apprenticeships                     |
      | Reviews         | Makers Academy Reviews \| Course Report |