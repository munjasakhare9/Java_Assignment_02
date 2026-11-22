package com.demo.enums;

public class Program1 {

	enum WEEKDAYS {
		MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY;
	}

	enum WEEKENDDAYS {
		SATURDAY, SUNDAY;
	}

	public static void main(String[] args) throws Exception {

		Course[] values = Course.values();

		for (Course c : values) {
			System.out.println(c);
		}
	}
}
