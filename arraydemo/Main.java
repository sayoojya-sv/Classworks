package org.ictkerala.arraydemo;

public class Main {
	
	public static void main(String[] args) {
		System.out.println("Employee-info");
		 Employee[] employee=new Employee[2];
	        for (int i=0;i<3;i++) {//read the details of each employee
	            employee[i]=new Employee();//allocating each object
	            employee[i].getDetails();
	        }
	        for(Employee e:employee) {
	            e.getDetails();
	        }
   }
}
		
//		Employee e1=new Employee("E01","Tina",23,45000);
//		Employee e2=new Employee("E02","Priya",23,45000);
//		Employee e3=new Employee("E03","Hana",23,45000);
//		Employee[] emp= {e1,e2,e3};
//		for(Employee e:emp) {
//			e.display();
//			System.out.println();
	
		



