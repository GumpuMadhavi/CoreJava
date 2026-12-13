/*Write a Java Program to Create an object for Arraylist 
using Collection Reference and Add multiple data of integers and strings and display them in console*/
package com.collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public class Basic {
	public static void main(String[] args) {
		Collection sc=new ArrayList<>();
		Map<String, Integer> map=new HashMap<>();
        sc.add(null);
        sc.add("java");
        sc.add("madhu");
        sc.add(1);
        
		map.put("yugi",5);
        System.out.println(sc);
        System.out.println(map);
	}

}
