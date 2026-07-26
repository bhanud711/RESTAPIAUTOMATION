package com.org;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class RamaraoSer  extends SriNithya{

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		SriNithya sn=new SriNithya();
FileOutputStream fos=new FileOutputStream("text.txt");
ObjectOutputStream oos=new ObjectOutputStream(fos);
oos.writeObject(sn);

FileInputStream fis=new FileInputStream("text.txt");
ObjectInputStream ois=new ObjectInputStream(fis);
SriNithya sn2=(SriNithya)ois.readObject();
System.out.println(sn2.i);
System.out.println(sn2.j);  


	}

}
