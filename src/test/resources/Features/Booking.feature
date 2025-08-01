Feature: Event Booking Functionality

  
    

  Scenario: Booking with valid user data 
    Given I open the booking form page
    When I enter booking details with valid data
    Then I submit the booking form
    And I must see booking confirmed message

  Scenario: Booking with invalid email 
  Given I open the booking form page
    When I entered booking details with invalid email
    Then I submit the booking form
    And I must see validation error message
    

  Scenario: Booking with invalid guest count
   Given I open the booking form page
    When I entered booking details with invalid guest count
    Then I submit the booking form
    And I must see validation error message
    
   Scenario: Booking with invalid first name
   Given I open the booking form page
    When I entered booking details with invalid first name
    Then I submit the booking form
    And I must see validation error message
    
    