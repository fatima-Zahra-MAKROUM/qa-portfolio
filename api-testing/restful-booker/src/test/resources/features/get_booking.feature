Feature: get booking by id
  Scenario Outline: <testCase> - booking not found
    When I search for the booking with id <bookingId>
    Then the status code should be 404
    And the response body should be "Not Found"
    Examples:
      | testCase   | bookingId |
      | TC-BOOK-15 | 99999999  |
      | TC-BOOK-16 | abc       |
      | TC-BOOK-17 | 0         |
