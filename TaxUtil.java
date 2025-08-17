package com.java.oops.inheritance.payrollsystem;

public class TaxUtil {

public double calculateTax(EmployeeTax e) {
		return Tax(e.calculateGrossSalary());
	}

public double calculateTax(Manager m) {
	return Tax(m.calculateGrossSalary());
}

public double calculateTax(Trainer t) {
	return Tax(t.calculateGrossSalary());
}

public double calculateTax(Sourcing s) {
	return Tax(s.calculateGrossSalary());
}

public double Tax(double gross) {
	if(gross>50000) {
		return gross*0.2;
		
	}
	else {
		return gross*0.05;
	}
}
}