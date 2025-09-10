package com.training.basics;

public class IncDecOperator {

	public static void main(String[] args) {
int a=10;
int b=20;
int c=30;
int x=a+ ++b+ c++;
int y=--x+ b-- +10;
System.out.println(x);
System.out.println(y);
	}

}
