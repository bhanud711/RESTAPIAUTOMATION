package com.org;
import io.restassured.*;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

public class EmpTest {
	@Test
	public void employee()
	{
		RestAssured.baseURI="https://jsonplaceholder.typicode.com";
		RestAssured.basePath="/posts";
		ValidatableResponse all = given()
		.when()
		.get()
		.then()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.log().all();
		
	}

}
