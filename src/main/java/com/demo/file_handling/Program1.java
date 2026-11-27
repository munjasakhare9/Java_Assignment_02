package com.demo.file_handling;

import java.io.File;
import java.io.IOException;

public class Program1 {
	public static void main(String[] args) throws IOException {
		File f1 = new File("E:/VMP/Java_Assignment_02/abc.txt");
		// File f1 = new File("E:\\VMP\\Java_Assignment_02\\abc.txt"); --> we can also
		// give path like this.
		f1.createNewFile();

		System.out.println("Is Exist :: " + f1.exists());
		System.out.println("Length of file :: " + f1.length());
		System.out.println("File name :: " + f1.getName());
		System.out.println("Can file write :: " + f1.canWrite());
		System.out.println("Can file read :: "+f1.canRead());
		
		// f1.delete()
	}
}
