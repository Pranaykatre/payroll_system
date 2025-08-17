package com.java.oops.inheritance.payrollsystem;

import BLC.EmployeeTax;
import BLC.Manager;
import BLC.Sourcing;
import BLC.TaxUtil;
import BLC.Trainer;

public class TaxCalculation {

	public static void main(String[] args) {
		
		EmployeeTax e1=new EmployeeTax(117, "Pranay", 51000, 2000, 1000); 
		
		
		Manager m1=new Manager(119, "kaushik",20000, 1000, 3000,1);
		
		Trainer t1=new Trainer(116,"Lord",15000,5000,2000,5,47);
		
		Sourcing s1=new Sourcing(118,"Java",40000,2000,2200,4,3,22);
		
		TaxUtil Tax= new TaxUtil();
		System.out.println();
		
		System.out.println("Employee gross salary is:"+e1.calculateGrossSalary());
		System.out.println("Employee tax  is: "+Tax.calculateTax(e1));
		
		System.out.println();
		
		System.out.println("Manager gross salary is:"+m1.calculateGrossSalary());
		System.out.println("Manager tax  is: "+Tax.calculateTax(m1));
		
		System.out.println();
		System.out.println("Trainner gross salary is:"+t1.calculateGrossSalary());
		System.out.println("Employee tax is: "+Tax.calculateTax(t1));
		
		System.out.println();
		
		System.out.println("Manager gross salary is:"+s1.calculateGrossSalary());
		System.out.println("Employee tax is: "+Tax.calculateTax(s1));
		
		
		
	}

}
