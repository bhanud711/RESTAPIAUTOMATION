package com.org;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ListUsersTest {

	@Test
	public void users()
	{
		RestAssured.baseURI="https://reqres.in/";
		RestAssured.basePath="api/users";
		Response res = given()
				.param("page", 2)
				.auth().none()
		.when()
		.get() 
		.then()
		.log().all()
		.extract().response();
		String jString = res.asString();
		//Assert.assertTrue(jString.contains("eve.holt@reqres.in"));
	}
}
