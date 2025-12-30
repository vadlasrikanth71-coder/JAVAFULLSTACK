package com.langfundmental;

public class Salary {
	int s;
	static double ta;
	static double i;
	double id;
	static double total;
	double salarytotal;

	public static void main(String[] args) {
		Salary s = new Salary();
		s.s = 10000;
		Salary.ta = 10000 * 0.12;

		Salary.i = 10000 * 0.03;
		s.id = 10000 * 0.02;
		Salary.total = Salary.ta + Salary.i;
		s.salarytotal = s.s + Salary.total - s.id;

		Salary.allowances();
		s.deduction();
		s.totalsalary();

	}

	static void allowances() {
		System.out.println("total allowance:" + total);

	}

	void deduction() {
		System.out.println("deduction:" + id);

	}

	void totalsalary() {
		System.out.println("total salary:" + salarytotal);
	}

}
