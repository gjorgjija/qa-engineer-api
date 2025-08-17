Feature: Making successful and unsuccessful registration through API

  Scenario: Verify registration request is successful using API
    Given I send post request with valid credentials to "/register"
    Then the response status code should be 201
    And the response should contain keys:
      | id    |
      | token |

  Scenario: Verify registration request is unsuccessful using API
    Given I send post request with only email in the payload to "/register"
    Then the response status code should be 400
    And the response contains appropriate error message