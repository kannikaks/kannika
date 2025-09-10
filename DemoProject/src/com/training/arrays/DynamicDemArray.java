package com.training.arrays;

import java.util.Scanner;

public class DynamicDemArray {

	public static void main(String[] args) {
int[][] marks=new int[3][];
marks[0]=new int[4];
marks[1]=new int[3];
//marks[2]=new int[2];
Scanner sc=new Scanner(System.in);
System.out.println("enter array number");


for(int i=0;i<marks.length;i++){
	System.out.println("enter row values");
	for(int j=0;j<marks[i].length;j++) {
		System.out.println("enter column values");
	marks[i][j]=sc.nextInt();
}
	}
for(int[] one:marks) {
	for(int val:one) {
		System.out.print(val +" ");
	}System.out.println();
}
sc.close();
	}

}
