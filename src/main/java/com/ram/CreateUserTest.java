package com.ram;

import org.testng.annotations.Test;
import static  io.restassured.RestAssured.given;

import java.util.HashMap;
public class CreateUserTest {
HashMap<String,String> hm=new HashMap<String,String>();
	@Test
	public void create()
	{
		hm.put("name", "morpheus");
		hm.put("job", "leader");
		given()
		//.header("Content-type", "application/json")
		.contentType("application/json")
		.auth().none()
		.body(hm)
		.when()
		.post("https://reqres.in/api/users")
		.then()
		.log().all();
	}
}
