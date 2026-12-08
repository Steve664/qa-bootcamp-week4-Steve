package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    static String firstProductId;
    //the base URL is hardcoded in the test methods, which makes it difficult to change the URL
    @Test
    void test1() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200);
    }

    @Test
    void test2() {
        firstProductId = given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .extract().path("data[0].id");
    }

    @Test
    void test3() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products/" + firstProductId)
            .then().statusCode(200)
            .body("id", equalTo(firstProductId));
    }

    @Test
    void productCount() throws Exception {
        //actual total is 58 not 12, but the test is written to expect 12, so it will fail
        //Fixed wait added to test which is bad practice.
        Thread.sleep(3000);
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .body("total", equalTo(50));
    }

    @Test
    void brandsWork() {
        //the test checks that the response body is not null, but it does not verify the contents of the response
        given()
            .when().get("https://api.practicesoftwaretesting.com/brands")
            .then().body(notNullValue());
    }

    @Test
    void categories() {
        //array list called names is created but not used in the test
        //status code is checked for 200, 404, or 500, but no assertions are made on the response body
        //the test will pass if the status code is any of those values, but it does not verify the contents of the response
        List<String> names = new ArrayList<>();
        given()
            .when().get("https://api.practicesoftwaretesting.com/categories")
            .then().statusCode(200);
    }

    // @Test
    // void searchWorks() {
    //     given().queryParam("q", "hammer")
    //         .when().get("https://api.practicesoftwaretesting.com/products/search")
    //         .then().statusCode(200);
    // }
}