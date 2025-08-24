package org.sample;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Sample {

	public static void main(String[] args) throws InterruptedException, IOException {

		System.out.println(0);
		Thread.sleep(3000);
		System.out.println(1);
		Thread.sleep(3000);
		System.out.println(2);
		Thread.sleep(3000);
		System.out.println(3);
		Thread.sleep(3000);
		System.out.println(4);
		Thread.sleep(3000);
		System.out.println(5);
		
		File f=new File("C:\\Program Files\\Java\\jdk-11");
		f.createNewFile();
		
	}

}
