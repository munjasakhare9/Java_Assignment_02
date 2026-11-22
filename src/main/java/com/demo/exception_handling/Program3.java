package com.demo.exception_handling;

public class Program3 {
	public static void main(String[] args) {

		try {
			System.out.println("Outer try started");
			int a=0;
			try {
				System.out.println("Inner try started");
				a = 10 / 0;

			} catch (ArithmeticException e) {

				System.out.println("Inner catch executed");

			} finally {
				System.out.println("Inner finally executed");
			}
			System.out.println("a=" + a);
			System.out.println("Outer try continued");

		} catch (Exception e) {
			System.out.println("Outer catch executed");

		} finally {
			System.out.println("Outer finally executed");
		}
	}
}