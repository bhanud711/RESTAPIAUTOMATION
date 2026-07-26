package com.work;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateTest {
	public static String myId;

	@Test
	public void objectCreate()
	{
		Response response = 
	            given()
	                .baseUri("https://api.restful-api.dev")
	                .basePath("/objects")
	                .contentType(ContentType.JSON)
	                .body(Map.of(
	                    "name", "Mithun iPhone",
	                    "data", Map.of(
	                        "year", 2019,
	                        "price", 1849.99,
	                        "CPU model", "Intel Core i9",
	                        "Hard disk size", "1 TB"
	                    )
	                ))
	            .when()
	                .post()
	            .then()
	                .statusCode(200)
	                .body("name", equalTo("Mithun iPhone"))
	                .body("data.year", equalTo(2019))
	                .body("data.price", equalTo(1849.99f))
	                .body("data['CPU model']", equalTo("Intel Core i9"))
	                .body("data['Hard disk size']", equalTo("1 TB"))
	                .extract().response();

	        // Print the entire response
	        System.out.println("Response Body:\n" + response.prettyPrint());
	        myId=response.path("id");
	        System.out.println(myId);
	        

}
}
