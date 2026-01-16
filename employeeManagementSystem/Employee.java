package com.employeeManagementSystem;

public class Employee {
	 int id;
	 String name,department;
	 double salary;
	
	Employee(int id)
	{
		this.id = id;
	}
	Employee(int id,String name,String department,double salary)
	{
		this.id = id;
		this.setName(name);
		this.setDepartment(department);
		this.setSalary(salary);
	}
	
	public int getID()
	{
		return id;
	}
	public String getDepartment()
	{
		return department;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public void setDepartment(String department)
	{
		this.department = department;
	}
	public void setSalary(double salary)
	{
		this.salary = salary;
	}
	
	@Override
	public String toString()
	{
		return "Employee[ID="+this.id+", Name="+this.name
				+", Department="+this.department+
				", Salary="+this.salary+"]";
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Employee s = (Employee) obj;
		return this.hashCode() == s.hashCode();
	}
	
	@Override
	public int hashCode()
	{
		return getID();
	}
	
}
