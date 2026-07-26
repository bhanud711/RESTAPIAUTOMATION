package com.org;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
public class AllObjects {
	@Test
public void objects()
{
	given()
	.when()
	.get("https://api.restful-api.dev/objects")
	.then()
	.log().all()
	.statusCode(200)
	.statusLine("HTTP/1.1 200 OK");
}
}
