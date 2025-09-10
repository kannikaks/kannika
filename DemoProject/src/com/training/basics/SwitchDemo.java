package com.training.basics;

import java.util.Scanner;

public class SwitchDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the season");
String wheather=sc.next();

switch(wheather.toUpperCase()) {
case "RAINY":
	System.out.println("Rainy seassion");
	break;
case "summer":
	System.out.println("summer seassion");
	break;
case "WINETR":
	System.out.println("winter seassion");
	break;

default :
	System.out.println("wrong seassion");
}
	}

}
