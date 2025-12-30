package com.langfundmental;

public class StationaryCompany {
	int rm = 18000;
	int lc = 12000;
	int foh = 6000;
	double  wmp = 0.05;
	double wsp=0.02;
	int ac=7000;
	int tp=2000;
	 double twp= wmp-wsp;
	 double pc=(rm+lc+foh+ac);
	 double scraploss =(rm*twp);
	 double tpc= pc+scraploss;
	 void pencost() {
		 double pencost=tpc/tp;
		 System.out.println("pencost"+pencost);
	 }
	
    
	public static void main(String[] args) {
		StationaryCompany sc= new StationaryCompany();
		sc.pencost();

	}
  
	 


}
