package com.langfundmental;

public class TestDemoDatatypes {
	class Dog {
		

		Dog(String n) {

			System.out.println(n);
		}
	}

	public void name() {
		new Dog("puppy");
	}

	public static void main(String[] args) {
		TestDemoDatatypes t = new TestDemoDatatypes();
		t.name();

	}

}
