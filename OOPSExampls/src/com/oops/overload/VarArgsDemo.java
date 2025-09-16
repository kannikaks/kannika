package com.oops.overload;

public class VarArgsDemo {

	static void sum(int...marks) {
		int sum=0;
		for(int mark : marks) {
			sum+=mark;
			
		}
		System.out.println(sum);
	}
	public static void main(String[] args) {

		 sum(20,90,98);
		 sum(20,90,98,23);
		 sum(20,90,98,100);
	}

}
