package com.work;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.myrest.CreateObjects;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteApi {
	public static String myId;

	@Test
	public void deleteObject()
	{
		Response response = 
	            given()
	                .baseUri("https://api.restful-api.dev/objects/")
	                .basePath(CreateTest.myId)
	                .contentType(ContentType.JSON)
	            .when()
	                .delete()
	            .then()
	                .statusCode(200)
	                .extract().response();

	        

}
}
