package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HW_RestAssured {

/*
HomeWork 2: Rest Assured - API Response Validation
API Endpoint: https://fakerestapi.azurewebsites.net/api/v1/Users
Objective: Validate API response headers and status
Test Requirements:
  1-Send GET request to the endpoint Validate
  2-response status code
  3-Validate response headers
  4-Verify server information
  Expected Assertions:
   1) Status code is 200
   2) Content-Type is "application/json"
   3)Server header contains "Kestrel"
   4)Transfer-Encoding is "chunked"

 */
    private static final String BASE_URL = "https://fakerestapi.azurewebsites.net";
    private static final String USERS_PATH = "/api/v1/Users";

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    void validateApiResponseHeaders() {

        // 1- Send GET request to the endpoint
        Response response =
                given()
                        .log().all()
                        .when()
                        .get(USERS_PATH)
                        .then()
                        .log().status()
                        .log().headers()
                        .extract()
                        .response();

        // 2- Validate response status code
        // Expected Assertion: 1) Status code is 200
        assertThat("Verify status code", response.statusCode(), is(200));

        // 3-Validate response headers
        // Expected Assertion: 2) Content-Type is "application/json"
        String contentType = response.getHeader("Content-Type");
        assertThat("Content-Type header should exist", contentType, notNullValue());
        assertThat("Content-Type must be application/json", contentType.toLowerCase(), startsWith("application/json"));

        // 4-Verify server information
        // Expected Assertion: 3) Server header contains "Kestrel"
        String serverHeader = response.getHeader("Server");
        assertThat("Server header should exist", serverHeader, notNullValue());
        assertThat("Server must contain Kestrel", serverHeader, containsString("Kestrel"));

        // Expected Assertion: 4) Transfer-Encoding is "chunked"
        String transferEncoding = response.getHeader("Transfer-Encoding");
        assertThat("Transfer-Encoding header should exist", transferEncoding, notNullValue());
        assertThat("Transfer-Encoding must contain chunked", transferEncoding.toLowerCase(), containsString("chunked"));
    }
}