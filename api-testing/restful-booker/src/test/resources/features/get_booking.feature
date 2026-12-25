Feature: get booking by id
  Scenario: booking not found
    When I search for the booking with id 99999999
    Then the status code should be 404
    And the response body should be "Not Found"