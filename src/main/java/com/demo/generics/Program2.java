package com.demo.generics;

public class Program2<T> {

	T obj;

	void add(T obj) {
		this.obj = obj;
	}

	T get() {
		return obj;
	}

	public static void main(String[] args) throws Exception {

		Program2<Integer> d1 = new Program2<>();
		d1.add(10);
		System.out.println(d1.get());

		Program2<String> d2 = new Program2<>();
		d2.add("Hi");
		System.out.println(d2.get());
	}
}
