package com.example.demo.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerSteps {

    private RequestSpecification request;
    private Response response;
    private String baseUrl = "http://localhost:8080";

    @Given("the customer API is running")
    public void apiIsRunning() {
        RestAssured.baseURI = baseUrl;
        request = RestAssured.given().contentType(ContentType.JSON);
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = request.get(endpoint);
    }

    @When("I send a POST request to {string} with body:")
    public void sendPostRequest(String endpoint, String body) {
        response = request.body(body).post(endpoint);
    }

    @When("I send a PUT request to {string} with body:")
    public void sendPutRequest(String endpoint, String body) {
        response = request.body(body).put(endpoint);
    }

    @When("I send a DELETE request to {string}")
    public void sendDeleteRequest(String endpoint) {
        response = request.delete(endpoint);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        assertEquals(expectedCode, response.getStatusCode(),
            "Status code mismatch. Response: " + response.getBody().asString());
    }

    @Then("the response should contain {string}")
    public void responseShouldContain(String text) {
        String body = response.getBody().asString();
        assertTrue(body.contains(text), "Response body did not contain: " + text);
    }

    @Then("the response field {string} should be {string}")
    public void verifyField(String field, String expected) {
        String actual = response.jsonPath().getString(field);
        assertEquals(expected, actual);
    }
}
