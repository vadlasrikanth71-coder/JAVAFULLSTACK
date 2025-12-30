package com.langfundmental;

public class ElectricityBill {
	double units=120.0;
	double rateperunit=6.0;
	static double gst=0.05;
	double basicbill=units*rateperunit;
	
	static double calculategst(double basicbill,double gst) {
		return basicbill*gst;
		
	}
	void generatelectricity() {
		System.out.println("BASICBILL:"+ basicbill);
		System.out.println("TOTALBIILL:" + (basicbill+calculategst(basicbill,gst)));
		System.out.println(calculategst(basicbill,gst));
		
	}


	public static void main(String[] args) {
		ElectricityBill e=new ElectricityBill(); 
	
		
		e.generatelectricity();
		
		
		
	}
	

}
