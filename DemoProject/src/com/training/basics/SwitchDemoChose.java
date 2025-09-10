package com.training.basics;

public class SwitchDemoChose {

	public static void main(String[] args) {
int a=10;
int b=20;
String choice="-";

switch(choice) {
case "+":
	System.out.println("Sum :" +(a+b));
	break;
case "-":
	System.out.println("Sub :" +(a-b));
	break;
case "*":
	System.out.println("Mul :" +(a*b));
	break;
case "/":
	System.out.println("div :" +(a/b));
	break;
default :
	System.out.println("Wrong chose" );
	
}
	}

}
