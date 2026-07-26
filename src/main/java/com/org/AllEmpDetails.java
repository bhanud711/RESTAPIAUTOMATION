package com.org;



import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
public class AllEmpDetails {
	
	public static void main(String args[])
	{
	RestAssured.baseURI="https://api.restful-api.dev/";
	RestAssured.basePath="objects";
	given()
	.when()
	.get()
	.then()
	.statusCode(200)
	.log().all();
	}

}
