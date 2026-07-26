package com.ram;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;

public class UsersModificationTest {
	@BeforeTest
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void getRequest() {
        Response response = given()
                .contentType(ContentType.JSON)
                .when()
                .get("/users?page=2")
                .then()
                .extract().response();
        int statusCode = response.getStatusCode();
        response.getStatusLine();
        System.out.println(statusCode);
//Assert.assertEquals(false, response.equals(response))
        //Assertions.assertEquals(200, response.statusCode());
       // Assertions.assertEquals("qui est esse", response.jsonPath().getString("title[1]"));
    }
}
