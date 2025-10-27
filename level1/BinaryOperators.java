/**
 * 
 */
package org.ictkerala.level1;

/*Discuss the binary operators
 * Arithmetic, Relational, Logical operators
 */
public class BinaryOperators {

	
	public static void main(String[] args) 
	{
	
	{   //Arithmetic operators
		int cost_toy=190, cost_pen=40, total_cost;
		total_cost = cost_toy+cost_pen;
		System.out.println(total_cost);
		System.out.println(total_cost-cost_pen);
		System.out.println("Cost of 5 Pens : " +cost_pen*5);
		System.out.println("Number of 5 rupee coins needed to buy a pen : "+cost_pen/5);
		System.out.println(cost_toy%3);
		double discount=cost_toy*5/100;
		System.out.println(discount);
		System.out.println(cost_toy-=discount);

	}
	
	{   //Relational Operators
		int neha_age=34, sunil_age=16;
		System.out.println(neha_age>sunil_age);
		System.out.println(neha_age<sunil_age);
		System.out.println(neha_age<=sunil_age);
		System.out.println(neha_age>=sunil_age);
		System.out.println(neha_age==sunil_age);
		System.out.println(neha_age!=sunil_age);

	}
	
	{ //Logical Operators
		int manager_salary=50000,junior_salary=20000;
		System.out.println(manager_salary>100 && manager_salary<60000);
		System.out.println(manager_salary>junior_salary || junior_salary==500);
		System.out.println(!(junior_salary>1000));
		
	}

	

}
}
