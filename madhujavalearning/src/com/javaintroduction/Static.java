package com.javaintroduction;
public class Static {
	public static void main(String args[]) {
		System.out.println("Main method started");
	}
	static {
		System.out.println("Static block loaded");
		System.out.println("Madhu is learning java");
	}
}
/*if main method is there static block afterwords main method will be executed otherwise 
Error: Main method not found in class com.javaintroduction.Static, please define the main method as:
public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application*/
//it checks main method is there are not but does not execute 