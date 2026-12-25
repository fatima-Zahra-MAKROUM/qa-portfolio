Feature: Partial update booking

  Background:
    Given I am authenticated

  Scenario: TC-BOOK-43 - update several fields
    Given a booking exists
    When I update the booking with:
      | firstname  | QaPatch |
      | totalprice | 300     |
    Then the status code should be 200
    And the firstname should be "QaPatch"
    And the totalprice should be 300

  Scenario: TC-BOOK-51 - update with an unknown field
    Given a booking exists
    When I update the booking with this body:
      """
      { "color": "red" }
      """
    Then the status code should be 200
    And the response body should not contain the field "color"

  @known-bugs
  Scenario: TC-BOOK-48 - update a non-existent booking
    When I update the booking with id 99999999 with:
      | lastname | X |
    Then the status code should be 404