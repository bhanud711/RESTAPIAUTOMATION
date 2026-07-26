package com.ram;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
public class UsersTest {

	@Test
	public void allUsers()
	{
		given()
		.when()
		.get("https://reqres.in/api/users?page=2")
		.then()
		.log().all();
	}
}
