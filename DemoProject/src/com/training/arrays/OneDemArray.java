package com.training.arrays;

public class OneDemArray {

	public static void main(String[] args) {
int[] nums=new int[5];
System.out.println(nums.length);
System.out.println(nums[1]);
nums[0]=10;
nums[1]=20;
nums[3]=99;
nums[4]=56;
//nums[5]=65;
System.out.println("coming out of array");
int sum=0;
for(int i=0;i<nums.length;i++) {
	int var=nums[i];
	//System.out.println(var);
	sum=sum+nums[i];
	
	
	

}
System.out.println(sum);
	}

}
