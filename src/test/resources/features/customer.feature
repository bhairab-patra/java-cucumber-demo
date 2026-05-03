Feature: Customer API CRUD Operations

  Background:
    Given the customer API is running

  Scenario: Get all customers
    When I send a GET request to "/api/customers"
    Then the response status code should be 200
    And the response should contain "Rahul Sharma"
    And the response should contain "Priya Singh"

  Scenario: Get a specific customer by ID
    When I send a GET request to "/api/customers/1"
    Then the response status code should be 200
    And the response field "name" should be "Rahul Sharma"
    And the response field "city" should be "Mumbai"

  Scenario: Get customer with invalid ID returns 404
    When I send a GET request to "/api/customers/9999"
    Then the response status code should be 404

  Scenario: Create a new customer
    When I send a POST request to "/api/customers" with body:
      """
      {
        "name": "Amit Kumar",
        "email": "amit@test.com",
        "city": "Bangalore"
      }
      """
    Then the response status code should be 201
    And the response field "name" should be "Amit Kumar"
    And the response field "city" should be "Bangalore"

  Scenario: Update existing customer
    When I send a PUT request to "/api/customers/1" with body:
      """
      {
        "name": "Rahul Sharma",
        "email": "rahul.new@test.com",
        "city": "Pune"
      }
      """
    Then the response status code should be 200
    And the response field "city" should be "Pune"
    

  Scenario: Delete a customer
    When I send a DELETE request to "/api/customers/2"
    Then the response status code should be 204

  