1package com.Employee;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeMain {

	public static void main(String[] args) {
		
			ArrayList<Employee> al = new ArrayList<Employee>();
			Scanner sc = new Scanner(System.in);
			while(true)
			{
			  System.out.println("Select choice");
			  System.out.println("1.Insert Employee details");
			  System.out.println("2.Delete Employee details");
			  System.out.println("3.Read all Employees details");
			  System.out.println("4.Update the Employee DEtails");
			  System.out.println("5.Exit"); 
			 
			  int choice=sc.nextInt();
			  switch(choice)
			  {
			  case 1:{
				  System.out.println("Enter emp details");
				  System.out.println("Enter Emp_ID: ");
				  int emp_id=sc.nextInt();
				  System.out.println("Enter Emp_name: ");
				  String name=sc.next();
				  System.out.println("Enter Emp_Age: ");
				  int age=sc.nextInt();
				  System.out.println("Enter Gender (M/F): ");
				  char gender=sc.next().charAt(0);
				  System.out.println("Enter the Designation: ");
				  String des=sc.next();
				  System.out.println("Enter the Salary : ");
				  double salary=sc.nextDouble();

				  Employee e= new Employee(emp_id,name, age, gender, des, salary);
				  al.add(e);
				  System.out.println("Inserted succesfully");
				  }break;

				  case 2:{

				  System.out.println("----------------------------------------------------------------------------------------------");

				  System.out.println("Enter the Emp_ID : ");

				  int eid=sc.nextInt();

				  for(int i=0;i<=al.size()-1;i++) {

				  Employee e=al.get(i);


				  if(e.getEmp_id()==eid) {


				  al.remove(e);



				  System.out.println("Removed Successfully...");

				  break;
				  }

				  }
				  System.out.println("-------------------------------------------------------------------------------------------");

				  }break;


				  case 3:{

				  System.out.println("----------------------------------------------------------------------------------------------");

				  

				  for(int i=0;i<=al.size()-1;i++) {
				  Employee e= al.get(i);
				  System.out.println(e);
				  }
				  System.out.println("---------------------------------------------------------------------------------------------");
				  }break;
				  case 4:{
					    System.out.print("Enter Employee ID to update: ");
					    int updateId = sc.nextInt();

					    boolean found = false;

					    for (Employee emp : al) {

					        if (emp.getEmp_id() == updateId) {

					            System.out.println("1. Update Designation");
					            System.out.println("2. Update Salary");
					            System.out.print("Enter your choice: ");

					            int ch = sc.nextInt();

					            if (ch == 1) {

					                System.out.print("Enter new Designation: ");
					                String d = sc.next();

					                emp.setDesignation(d);

					                System.out.println("Designation updated successfully!");

					            } else if (ch == 2) {

					                System.out.print("Enter new Salary: ");
					                double newSalary = sc.nextDouble();

					                emp.setSal(newSalary);

					                System.out.println("Salary updated successfully!");

					            } else {

					                System.out.println("Invalid choice!");
					            }

					            found = true;
					            break;
					        }
					    }

					    if (!found) {
					        System.out.println("Employee ID not found!");
					    }

					    break;
				  }

				  case 5:{
				  System.exit(0);

				  }break;

				  default:{

				  System.out.println("Invalid Choice");
				
			}
			  }
	}

	}
}