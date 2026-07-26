package com.org;

import org.apache.commons.lang3.RandomStringUtils;

import com.github.javafaker.Faker;

public class TempDataTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String name=RandomStringUtils.randomAlphabetic(2);
System.out.println(name);
Faker fk=new Faker();
System.out.println(fk.name().firstName()); 
System.out.println(fk.number().digits(10));
System.out.println(fk.phoneNumber());
System.out.println(fk.job().position());
System.out.println(fk.address().fullAddress());
System.out.println(fk.country().flag());
System.out.println(fk.book().author());

	}

}
