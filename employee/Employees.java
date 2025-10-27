package org.ictkerala.employee;

public class Employees {

	public static void main(String[] args) {
		Employee s_employee = new Employee();
		s_employee.getDetails();
		Employee r_employee = new Employee("Sam",236);
		r_employee.getDetails();
		Employee t_employee=new Employee("Tina",237,56747);
		t_employee.showDetails();
		t_employee.showDetails("Employee Info: ");
		t_employee.showDetails(true);
    

	}

}
