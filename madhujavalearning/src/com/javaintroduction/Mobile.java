/*Mobile Details
Create a class MobileVariables.
- Static variables: brandName, country.
- Instance variables: modelName, price.
- Initialize and print all variables.*/
package com.javaintroduction;
public class Mobile {
    static String brandName;
    static String country;
    String modelName;
    int price;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		brandName="vivo";
		country="India";
        System.out.println("brandName:"+brandName);
        System.out.println("country:"+country);
        Mobile m=new Mobile();
        m.modelName="samsung";
        m.price=10000;
        System.out.println("modelName:"+m.modelName);
        System.out.println("pirce:"+m.price);
	}

}
