package com.oops.basics;

public class EmployeeMain {
	public static void main(String[] args) {
		EmployeeClass employeeClass = new EmployeeClass();
		employeeClass.empName = "kannika";
		employeeClass.empId=20;
		employeeClass.salary=20000.0;
		System.out.println("Employee Name: " +employeeClass.empName);
		System.out.println("Employee Id: " +employeeClass.empId);
		System.out.println("Employee Salary: " +employeeClass.salary);

		EmployeeClass employeeClass2  = new EmployeeClass();
		employeeClass2.empName="venu";
		employeeClass2.empId=201;
		employeeClass2.salary=200000.0;
		System.out.println("Employee Name: " +employeeClass2.empName);
		System.out.println("Employee Id: " +employeeClass2.empId);
		System.out.println("Employee Salary: " +employeeClass2.salary);
		employeeClass.getDetails();
		System.out.println(employeeClass2.greet("hello "));

}
}
