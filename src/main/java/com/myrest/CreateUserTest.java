package com.myrest;

import java.util.HashMap;
import java.util.HashSet;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
public class CreateUserTest {
	@Test
public void create()
{
HashMap payLoad=new HashMap();
HashMap dataLoad=new HashMap();
payLoad.put("name", "RamaraoPhone");
dataLoad.put("year", "2025");
dataLoad.put("price", "1849.99");
dataLoad.put("CPU model", "Intel Core i9");
dataLoad.put("Hard disk size","1TB");
payLoad.put("data", dataLoad);
given()
.contentType("application/json")
.body(payLoad)
.when()
.post("https://api.restful-api.dev/objects")
.then()
.statusCode(200)
.log().all()
.extract().response();
}
}
