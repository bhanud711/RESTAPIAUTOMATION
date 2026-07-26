package com.core;

import java.util.HashMap;

public class CollectionProgram3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
HashMap abc=new HashMap();
HashMap def=new HashMap();
abc.put("name", "Mithun Mobile");
def.put("year", "2019");
def.put("price", "1849.99");
def.put("CPU model", "Intel Core i9");
def.put("Hard disk size", "1 TB");
abc.put("data", def);
System.out.println(abc);
	}

}
