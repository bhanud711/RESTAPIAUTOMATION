package com.core;

import java.util.ArrayList;

public class CollectionsProgram1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList bbc=new ArrayList<String>();
		bbc.add("Rama");
		bbc.add("Sita");
		bbc.add("Hanuma");
		bbc.add("Gopi");
		System.out.println(bbc);
		bbc.add("Hari");
		bbc.add("Sita");
		System.out.println(bbc);
		System.out.println(bbc.get(2));
		}

}
