package com.demo.file_handling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriter_Program4 {
	public static void main(String args[]) throws IOException {
		FileWriter fw = new FileWriter("file.txt", true);
		BufferedWriter bfw = new BufferedWriter(fw);
		bfw.append("Computer");
		bfw.close();
	}
}
