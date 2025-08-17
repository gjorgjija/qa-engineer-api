Feature: Interacting with users using API

  Scenario: Retrieve list of users
    Given I send get request to "/users"
    Then  the response status code should be 200
    And the response should contain keys:
      | page          |
      | per_page      |
      | total         |
      | total_pages   |
      | data          |
    Then I validate response contains list of users