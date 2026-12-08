package io.tana.bootcamp;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;
import org.hamcrest.Matchers;
public class getApiTest {
    @Test 
    void getApiTest() {
    String url = "https://reqres.in/api/users";
    ValidatableResponse response = RestAssured.given().queryParam("page", 2).when().get(url)
    .then().assertThat().statusCode(200).body("data.email", Matchers.hasItem("michael.lawson@reqres.in")).body("data[0].id", Matchers.equalTo(7));
    response.log().body();
    }

    @Test 
    void getSingleUserApiTest() {
    String url = "https://reqres.in/api/users/2";
    ValidatableResponse response = RestAssured.given().when().get(url)
    .then().assertThat().statusCode(200).body("data.email", Matchers.equalTo("janet.weaver@reqres.in"));
    response.log().body();
}

}
