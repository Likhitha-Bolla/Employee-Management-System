package com.Employee;

public class Employee 
{
	private int emp_id;
	private String emp_name;
	private int age;
	private char gender;
	private String designation;
	private double sal;
	public Employee(int emp_id, String emp_name, int age, char gender, String designation, double sal) {
		
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		this.age = age;
		this.gender = gender;
		this.designation = designation;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", age=" + age + ", gender=" + gender
				+ ", designation=" + designation + ", sal=" + sal + "]";
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public String getEmp_name() {
		return emp_name;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}	
}