package com.org;

import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.RestAssured;

public class FileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https;//postman-echo.com";
		RestAssured.basePath="/post";
		given()
		.multiPart(new File("path of the json"))
		.when()
		.post()
		.then()
		.statusCode(200);
	}

}
