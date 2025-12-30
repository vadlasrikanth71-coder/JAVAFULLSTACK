package com.langfundmental;

import java.math.BigDecimal;

public class Company {
	String employeename="Raju";
    BigDecimal monthlysalary= new BigDecimal("5000") ;
    BigDecimal pdf = new BigDecimal("3");
    BigDecimal precentage= new BigDecimal("100");
    BigDecimal pf=pdf.divide(precentage);
    BigDecimal cgst = new BigDecimal("7");
    BigDecimal precent= new BigDecimal("100");
    BigDecimal pf1=cgst.divide(precent);
    BigDecimal da = new BigDecimal("8");
    BigDecimal prec= new BigDecimal("100");
    BigDecimal pf2=da.divide(precent);
   
    

    
    {
    	System.out.println("EmployeeName:" + employeename);
    	System.out.println("Monthly Salary:" + monthlysalary);
    	BigDecimal v1= monthlysalary.multiply(pf);
    	BigDecimal v2= monthlysalary.multiply(pf1);
    	BigDecimal v3= monthlysalary.multiply(pf2);
    	System.out.println("pf deducted:"+v1);
    	System.out.println("pf1 deducted:"+v2);
    	System.out.println("pf2 added:"+v3);
    	BigDecimal v4= monthlysalary.subtract(v1).add(v3).subtract(v2);
    	BigDecimal month = new BigDecimal("12.0");
    	System.out.println("MONTHLYSALARY:"+v4);
    	System.out.println("YEAR SALARY:"+ v4.multiply(month));
    	

    	

    }

	public static void main(String[] args) {
	Company c=new Company();
	System.out.println(c.pf);
	System.out.println(c.pf1);
	System.out.println(c.pf2);
	 

	}

}
