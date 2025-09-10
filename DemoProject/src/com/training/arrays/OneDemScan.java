package com.training.arrays;

import java.util.Scanner;

public class OneDemScan {

	public static void main(String[] args) {
		int[] nums=new int[4];

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter nums");
		for(int i=0;i<nums.length;i++) {
			nums[i]=sc.nextInt();
		}
		for(int val:nums) {
			System.out.println(val);
		}
		System.out.println(nums.toString());
		sc.close();
	}

}
