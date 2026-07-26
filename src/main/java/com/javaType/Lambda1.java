package com.javaType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Lambda1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> al=new ArrayList<String>();
		al.add("ravi");
		al.add("gopi");
		al.add("murali");
		al.add("veanue");
		al.add("hari");		
		al.forEach((p)->{System.out.println(p);});
		List<String> abc = al.stream().sorted().collect(Collectors.toList());
		System.out.println("After Sorting");
		System.out.println(abc);
		
		//List<String> beforesort=product_items.stream().map(item->item.getText()).collect(Collectors.toList());
		//List<String> aftersort=product_items.stream().map(item->item.getText()).sorted().collect(Collectors.toList());
		
		}

}
