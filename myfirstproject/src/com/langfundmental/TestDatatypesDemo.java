package com.langfundmental;

import java.math.BigDecimal;
import java.math.BigInteger;

public class TestDatatypesDemo {
	BigInteger b;
	BigDecimal d;

	public static void main(String[] args) {
		TestDatatypesDemo t= new TestDatatypesDemo();
		BigInteger b = new BigInteger("100000000000000");
		BigInteger b1 = new BigInteger("100000000000000");
        System.out.println(b.add(b1));
        System.out.println(b.multiply(b1));
        System.out.println(b.divide(b1));
        System.out.println(b.subtract(b1));
        BigDecimal d = new BigDecimal("100000000000000.000");
        BigDecimal d1 = new BigDecimal("100000000000000.000");
        System.out.println(d.add(d1));
        System.out.println(d.multiply(d1));
        System.out.println(d.divide(d1));
        System.out.println(d.subtract(d1));
	}

}
