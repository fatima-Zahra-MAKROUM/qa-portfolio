Feature: get booking by id
  Scenario Outline: booking not found
    When I search for the booking with id <bookingId>
    Then the status code should be 404
    And the response body should be "Not Found"
    Examples:
    |bookingId|
    |99999999 |
    |abc      |
    |0        |
