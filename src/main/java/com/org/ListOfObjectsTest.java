package com.org;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
public class ListOfObjectsTest {

	@Test
	public void listObjects()
	{
		given()
		.header("Content-Type", "application/json")
		.auth().none()
		.when()
		.get("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.log().all()
		.body("name[2]", equalTo("Apple iPhone 12 Pro Max"))
		.body("data[2].color", equalTo("Cloudy White"))
		.body("name", hasItems("Apple iPhone 12 Mini, 256GB, Blue"));
	}
}
