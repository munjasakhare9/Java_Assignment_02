package com.demo.enums;

interface PInner2 {
	void innerMethod();
}

public class Outer2 {
	private class Inner implements PInner2 {
		public void innerMethod() {
			System.out.println("innerMethod executed...");
		}
	}

	public Inner getInner() {
		return new Inner();
	}

	public static void main(String[] args) {
		Inner p = new Outer2().getInner();
		p.innerMethod();
	}
}
