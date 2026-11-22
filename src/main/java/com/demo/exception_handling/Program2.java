package com.demo.exception_handling;

public class Program2 {
	public static void main(String[] args) {
		System.out.println("Program ended...");
		int a[] = new int[2];
		System.out.println("out of try");
		try {
			System.out.println("Access invalid element" + a[3]);
			/* the above statement will throw ArrayIndexOutofBoundException */

		} catch (IndexOutOfBoundsException e) {
			System.out.println(e);
		} finally {
			System.out.println("finally is always executed.");
		}

		System.out.println("Program ended...");

	}
}
