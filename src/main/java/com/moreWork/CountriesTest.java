package com.moreWork;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
import org.testng.annotations.Test;
public class CountriesTest {

	@Test
	public void country()
	{
		given()
		.contentType("application/json")
		.when()
		.get("https://restcountries.com/v3.1/name/india")
		.then()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.log().all()
		.body("name[0].nativeName.eng.official",equalTo("British Indian Ocean Territory"))
		.body("languages.eng",hasItems("English"));
	}
}
