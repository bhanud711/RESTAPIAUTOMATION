package com.myrest;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

public class FakeProductAddingTest {
	
	@Test
public void fakeProduct()
{
	HashMap hm=new HashMap();
	hm.put("id", "1430639");
	hm.put("title", "Project Lead");
	hm.put("price", "20.56");
	hm.put("description", "QA Lead");
	hm.put("category", "Automation");
	hm.put("image", "http://example.com");
	 
	given()
	.header("Content-Type","application/json")
	.contentType("Content-Type.json")
	.body(hm)
	.auth().none()
	.when()
	.post("https://fakestoreapi.com/users")
	.then()
	.log().all();
}
}
