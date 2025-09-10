package com.training.basics;

public class TypeConversion {

	public static void main(String[] args) {
		int x = 50;
		
		//upcasting
		long y = x * 2;
		double z = x + y;
		
		//Downcasting
		float a = (float) z;
		System.out.println(+y + " " + z + " " + a);

	}

}
