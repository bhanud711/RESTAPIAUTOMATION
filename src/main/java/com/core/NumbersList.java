package com.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NumbersList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Integer> al=new ArrayList<Integer>();
al.add(1);
al.add(2);
al.add(3);
al.add(4);
al.add(5);
al.add(6);
al.add(7);
al.add(8);
al.add(9);
al.add(10);
List<Integer> onlyDiv = al.stream().filter(n -> n % 5 == 0).sorted().collect(Collectors.toList());
System.out.println(onlyDiv);
	}

}
