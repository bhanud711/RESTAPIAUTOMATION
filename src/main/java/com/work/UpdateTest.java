package com.work;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateTest extends CreateTest{
	public static String myId;
	
	@Test
	public void UpdateObject(){
		Response response = 
	            (Response) given()
		    .baseUri("https://api.restful-api.dev/objects/")
		    .basePath(CreateTest.myId)
		    .contentType(ContentType.JSON)
		    .body(Map.of(
		        "name", "Apple MacBook Pro 16",
		        "data", Map.of(
		            "year", 2025,
		            "price", 1849.99,
		            "CPU model", "Intel Core i9",
		            "Hard disk size", "2 TB"
		        )
		    ))
		.when()
		    .put()
		.then()
		    .statusCode(200)
		    .body("name", equalTo("Apple MacBook Pro 16"))
		    .body("data.year", equalTo(2025))
		    .body("data.price", equalTo(1849.99f))
		    .body("data['CPU model']", equalTo("Intel Core i9"))
		    .body("data['Hard disk size']", equalTo("2 TB"))
		    .extract().response();	
}
}
