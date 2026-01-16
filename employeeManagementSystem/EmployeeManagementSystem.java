package com.employeeManagementSystem;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementSystem {
	static List<Employee> employees = new ArrayList<Employee>();
	static int count = 0;
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
		System.out.println("Welcome to Employee Management System\r\n"
				+ "\r\n"
				+ "1.Add Employee\r\n"
				+ "2.Display All Employees\r\n"
				+ "3.Update Employee\r\n"
				+ "4.Delete Employee\r\n"
				+ "5.Search Employee by ID\r\n"
				+ "6.Count Employees by Department\r\n"
				+ "7.Exit");
		EmployeeManagementSystem emp = new EmployeeManagementSystem();
		while(true)
		{
			System.out.print("\nChoose an option: ");
			int option = sc.nextInt();
			if(option==7)
			{
				break;
			}
			switch(option)
			{
			case 1:
				emp.addEmployee();
				break;
			case 2:
				emp.displayEmployees();
				break;
			case 3:
				emp.updateEmployee();
				break;
			case 4:
				emp.deleteEmployee();
				break;
			case 5:
				emp.searchEmployee();
				break;
			case 6:
				emp.countByDepartment();
				break;
			default:
				System.out.println("Invalid option");
			}
		}
	}
	
	public void addEmployee()
	{
		int duplicated = 0;
		System.out.print("\nEnter Employee ID: ");
		int id = sc.nextInt();
		Employee emp = new Employee(id);
		for(Employee e:employees)
		{
			if(e.equals(emp))
			{
				duplicated++;
				System.out.println("Employee with ID "+id+" already exits!\nCannot add duplicate.");
				break;
			}
		}
		if(duplicated==0)
		{
			System.out.print("Enter Name: ");
			String name = sc.next();
			System.out.print("Enter Department: ");
			String department = sc.next();
			System.out.print("Enter Salary: ");
			double salary = sc.nextDouble();
			employees.add(new Employee(id,name,department,salary));
			System.out.println("Employee added sucessfully!");
			displayEmployees();
		}
	}
	
	public void displayEmployees()
	{
		System.out.println("\nCurrent Employees:");
		for(Employee e:employees)
		{
			System.out.println(e);
		}
	}
	
	public void updateEmployee()
	{
		System.out.print("Enter Employee ID to update: ");
		int id = sc.nextInt();
		for(Employee e:employees)
		{
			if(e.getID()==id)
			{
				System.out.print("Enter Detail to update: ");
				String option = sc.next();
				if(option.equalsIgnoreCase("Name"))
				{
					System.out.print("Enter Name: ");
					String name = sc.next();
					e.setName(name);
					System.out.println("Employee "+option+" has been updated");
				}
				else if(option.equalsIgnoreCase("Department"))
				{
					System.out.print("Enter Department: ");
					String department = sc.next();
					e.setDepartment(department);
					System.out.println("Employee "+option+" has been updated");
				}
				else if(option.equalsIgnoreCase("Salary"))
				{
					System.out.print("Enter Salary: ");
					double salary = sc.nextDouble();
					e.setSalary(salary);
					System.out.println("Employee "+option+" has been updated");
				}
			}
		}
		displayEmployees();
	}
	
	public void deleteEmployee()
	{
		System.out.print("Enter Employee ID to delete: ");
		int id = sc.nextInt();
		for(Employee e:employees)
		{
			if(e.getID()==id)
			{
				employees.remove(e);
				System.out.println("Employee deleted successfully.");
				break;
			}
		}
		displayEmployees();
	}
	
	public void searchEmployee()
	{
		System.out.print("Enter Employee ID to search: ");
		int id = sc.nextInt();
		for(Employee e:employees)
		{
			if(e.getID()==id)
			{
				System.out.println("\nEmployee Details:");
				System.out.println(e);
				break;
			}
		}
		
	}
	
	public void countByDepartment()
	{
		System.out.print("Enter department to count: ");
		String dep = sc.next();
		for(Employee e:employees)
		{
			if(e.getDepartment().equalsIgnoreCase(dep))
			{
				count++;
			}
		}
		System.out.println("Number of employees in "+dep+": "+count);
	}
}
