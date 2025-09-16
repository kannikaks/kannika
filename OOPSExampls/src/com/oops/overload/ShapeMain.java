package com.oops.overload;

public class ShapeMain {

	public static void main(String[] args) {

		Shape shape = new Shape();
		shape.area(20);
		shape.area(12.0f);
		
		
		//System.out.println((shape.area(12, 10));
		System.out.println(shape.area(10, (int)20.0f));
	}

}
