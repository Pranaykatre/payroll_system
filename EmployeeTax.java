package com.java.oops.inheritance.payrollsystem;

public class EmployeeTax {
private int employeeId;
private String employeeName;
private double basicSalary;
private double HRAPer;
private double DAPer;

public EmployeeTax(int employeeId, String employeeName, double basicSalary, double hRAPer, double dAPer) {
	
	this.employeeId = employeeId;
	this.employeeName = employeeName;
	this.basicSalary = basicSalary;
	HRAPer = hRAPer;
	DAPer = dAPer;
}

public double calculateGrossSalary() {
	double gross=basicSalary +HRAPer +DAPer;
	return gross;
}

}
