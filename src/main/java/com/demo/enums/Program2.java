package com.demo.enums;

interface PInner {
	void innerMethod();
}

class Demo {
	private class Inner implements PInner {
		public void innerMethod() {
			System.out.println("inner method called...");
		}
	}

	public Inner getInner() {
		return new Inner();
	}
}

public class Program2 {
	public static void main(String[] args) {
		//1.
		Demo d = new Demo();
		PInner p = d.getInner();
		p.innerMethod();
		
		//2.
		PInner i=new Demo().getInner();
		i.innerMethod();
	}

}
