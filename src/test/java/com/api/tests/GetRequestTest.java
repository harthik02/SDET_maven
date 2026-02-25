package com.api.tests;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class GetRequestTest {

    @Test
    public void getUser() {

        given()
        .when()
            .get("https://reqres.in/api/users/2")
        .then()
            .statusCode(403);

    }
}