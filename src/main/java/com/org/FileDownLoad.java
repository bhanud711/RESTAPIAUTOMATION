package com.org;

import java.io.File;

import com.fasterxml.jackson.databind.deser.Deserializers.Base;

import static io.restassured.RestAssured.given;
public class FileDownLoad {

	public static long getSize()
	{
		File base=new File(".//ExpectedFiles//prasanth.zip");
		return base.length();
	}
public void download()
{
	byte[] download=given()
	.when()
	.get("https://chercher.tech/files/minion.zip")
	.then()
	.extract().asByteArray();
	System.out.println("Expected File Size"+FileDownLoad.getSize());
	System.out.println("Actual File Size"+download);
	
	
}
}
