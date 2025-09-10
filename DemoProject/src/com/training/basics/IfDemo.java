package com.training.basics;

public class IfDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int age=18;
if(age>=18) {
	System.out.println("Eligible to vote");
}
else{
	System.out.println("not Eligible to vote");
}

int m1=90;
int m2=95;
int m3=90;
int sum=m1+m2+m3;
double avg=sum/3;
System.out.println(sum);
System.out.println(avg);
if(avg>=90) {
	System.out.println("grade A");
}
else if(avg>=70) {
	System.out.println("grade B");
}
else if(avg>=35) {
	System.out.println("grade C");
}
else {
	System.out.println("Fail");
}
	}

}
