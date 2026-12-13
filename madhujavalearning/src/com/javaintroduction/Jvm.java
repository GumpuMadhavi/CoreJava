package com.javaintroduction;

public class Jvm {

	public static void main(String[] args) throws ClassNotFoundException {
//		The below one is loading with the help of BootStrap class loader
		System.out.println(Class.forName("java.lang.System"));
//		The below one is loading with the help of Application class loader 
		System.out.println(Class.forName("com.javaintroduction"));
//		com.mysql.cj.jdbc.Driver
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));
	}

}
