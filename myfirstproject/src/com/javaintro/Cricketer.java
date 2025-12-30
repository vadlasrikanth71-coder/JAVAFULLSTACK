package com.javaintro;

public class Cricketer {
	//step1: declaration
	//static
	static int countryId;
	static String countryName;
	// non-static or instance
	int jerseyNo;
	String cricketerName;

	public static void main(String[] args) {
		System.out.println("Welcome to India Cricket team !!");
		
		//creating object of a class
		//LHS:cricketer is a class name & virat is a Reference variable for an object
		//RHS:new is a keyword to create object with the help of constructor
		//Cricketer()is a constructor
		System.out.println("Object info ***********");
		Cricketer vk = new Cricketer();
		// step2: initialization
		countryId = 91;
		countryName =" India";
		
		vk.jerseyNo = 18;
		vk.cricketerName = "virat Kohli";
		
		//step3: Accessing static data directly
		System.out.println("Country ID : "+ countryId);
		System.out.println("Country Name : "+ countryName);
		System.out.println("Jersey number : " + vk.jerseyNo);
		System.out.println("Cricketer Name : "+vk.cricketerName);
		
		System.out.println("object2 info *************");
		Cricketer msd = new Cricketer();
	    msd .jerseyNo = 7;
	    msd .cricketerName="m s Dhoni";
		System.out.println("Country ID : "+ countryId);
		System.out.println("Country Name : "+ countryName);
		
		System.out.println("Jersey number : " + msd.jerseyNo);
		System.out.println("Cricketer Name :" +msd.cricketerName);
		System.out.println("object3 info *************");
		Cricketer rs = new Cricketer();
		rs .jerseyNo = 45;
		rs .cricketerName="Rohit Sharma";
		System.out.println("Country ID : "+ countryId);
		System.out.println("Country Name : "+ countryName);
		
		System.out.println("Jersey number : " + rs.jerseyNo);
		System.out.println("Cricketer Name :" +rs.cricketerName);

		System.out.println("object4 info *************");
		Cricketer kl = new Cricketer();
		countryId = 92;
		countryName = "bharath";
		kl .jerseyNo =1 ;
		kl .cricketerName="Lokesh Rahul";
		System.out.println("Country ID : "+ countryId);
		System.out.println("Country Name : "+ countryName);
		
		System.out.println("Jersey number : " + kl.jerseyNo);
		System.out.println("Cricketer Name :" +kl.cricketerName);
		System.out.println("object5 info *************");
		Cricketer jaddu = new Cricketer();
		//kl .jerseyNo =1 ;
		//kl .cricketerName="Lokesh Rahul";
		System.out.println("Country ID : "+ countryId);
		System.out.println("Country Name : "+ countryName);
		
		System.out.println("Jersey number : " + jaddu.jerseyNo);
		
		System.out.println("Cricketer Name :" +jaddu.cricketerName);


	}

}
