package com.javaintroduction;

public class CricketerVariables {
    //Global variables static and instance
	static String countryname;//Declaration
	static int countryid;
	int jerseynumber;
	String CricketerName;
	public static void main(String[] args) {
		countryname="India";//Initialization
		countryid=91;
		System.out.println("Country id:"+countryid);
        System.out.println("country name:"+countryname);
        CricketerVariables vk=new CricketerVariables();
//        class name+object reference variable=new is a keyword in java to create object
//        constructor calling //new+CricketerVariables();object initialization
        vk.jerseynumber=18;
        vk.CricketerName="viratkohli";
        System.out.println("Cricketername:"+vk.CricketerName);
        System.out.println("jerseynumber:"+vk.jerseynumber);
        countryname="Bharath";
		countryid=92;
		System.out.println("Country id:"+countryid);
        System.out.println("country name:"+countryname);
        CricketerVariables ab=new CricketerVariables();
        ab.jerseynumber=4;
        ab.CricketerName="abhishek";
        System.out.println("Cricketername:"+ab.CricketerName);
        System.out.println("jerseynumber:"+ab.jerseynumber);
        CricketerVariables kl=new CricketerVariables();
        kl.jerseynumber=1;
        kl.CricketerName="kl Rahul";
        System.out.println("Country id:"+countryid);
        System.out.println("country name:"+countryname);
        System.out.println("Cricketername:"+kl.CricketerName);
        System.out.println("jerseynumber:"+kl.jerseynumber);
	}

}
