package com.training.arrays;

import java.util.Scanner;

public class TwoDemArray {

	public static void main(String[] args) {
int[][] marks=new int[3][2];
Scanner sc=new Scanner(System.in);
System.out.println("enter array number");
//marks[0][0]=90;
//marks[0][1]=10;
//marks[1][0]=20;
//marks[1][1]=30;
//marks[2][0]=40;
//marks[2][1]=50;

for(int i=0;i<marks.length;i++){
	for(int j=0;j<marks[i].length;j++) {
	marks[i][j]=sc.nextInt();
}
	}
for(int[] one:marks) {
	for(int val:one) {
		System.out.print(val +" ");
	}System.out.println();
}
	}

}
