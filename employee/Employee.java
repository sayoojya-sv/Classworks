package org.ictkerala.employee;

public class Employee {
	String name;
	int id;
	double salary;
	
	Employee(){
		name = "Say";
		id = 345;
		salary = 34890;
	}
	//Parametrized constructors
	Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	Employee(String name,int id,double salary){
		this.name=name;
		this.id=id;
		this.salary=salary;
		System.out.println("Constructor with all details called");

	}
	
	//overloaded 
		void showDetails(){
			System.out.println("name= "+name);
			System.out.println("id= "+id);
			System.out.println("salary= "+salary);
			
		}
		
		void showDetails(String prefix) {
			System.out.println(prefix);
			System.out.println("name= "+name);
			System.out.println("id= "+id);
			System.out.println("salary= "+salary);
		}
//		double showDetails(boolean include_bonus) {
//			if(include_bonus)
//			double Stritotal = salary + (salary * (10/100));
//            System.out.println("Salary with 10% bonus: " + total);
//            return salary;
			
//		}
		
		double showDetails(boolean includeBonus) {
	        if (includeBonus) {
	            double total = salary + (salary * 0.10);
	            System.out.println("10% bonus: " + total);
	            return total;
	        } else {
	            System.out.println("Salary without bonus: " + salary);
	            return salary;
	        }
	    }
		
	void getDetails() {
		System.out.println("Employee Info: ");
		System.out.println("Name: "+name);
		System.out.println("id: "+id);
		System.out.println("salary: "+salary);
	}
}
