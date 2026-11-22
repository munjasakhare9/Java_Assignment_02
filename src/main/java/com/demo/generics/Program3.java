package com.demo.generics;


public class Program3<T1, T2> {

	T1 obj1;
	T2 obj2;

	Program3(T1 obj1, T2 obj2) {
		this.obj1 = obj1;
		this.obj2 = obj2;
	}

	void print() {
		System.out.println(obj1 + ", " + obj2);
	}

	public static void main(String[] args) throws Exception {
		Program3<Integer, String> d1 = new Program3<>(101, "Ram");
		d1.print();

		Program3<String, Long> d2 = new Program3<>("Ashok", 798686868l);
		d2.print();

		Program3<String, Boolean> d3 = new Program3<>("Raju", true);
		d3.print();
	}
}

