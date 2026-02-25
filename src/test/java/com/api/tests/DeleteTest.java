package com.api.tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteTest {

    @Test
    public void deleteProductTest() {

        given()
            .log().all()
        .when()
            .delete("https://dummyjson.com/products/1")
        .then()
            .log().all()
            .statusCode(200);
    }
}