/*Assignment 9: Sort Employees Based on Salary
Description:
Create an Employee class containing employee ID, employee name, and salary.
Sort employees based on salary in ascending order.
Requirements:
Create an Employee class.
Store multiple Employee objects in an ArrayList.
Use sorted() and Comparator.comparing().
Sort employees based on salary.
Input:
ID	Name	Salary
101	Amit	45000
102	Rahul	30000
103	Sneha	60000
104	Priya	40000
Expected Output:
ID	Name	Salary
102	Rahul	30000
104	Priya	40000
101	Amit	45000
103	Sneha	60000*/



import java.util.*;
import java.util.stream.*;
import java.util.function.*;
class Employee{
	private int id;
	private String name;
	private int salary;
	Employee(int id,String name,int salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public int getId()
	{
		return id;
	}
	
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setSalary(int salary)
	{
		this.salary=salary;
	}
	public int getSalary()
	{
		return salary;
	}
}
class Qs59
{
	public static void main(String[]args)
	{
		List<Employee>al=new ArrayList<>();
		al.add(new Employee(1,"Sai",57000));
		al.add(new Employee(2,"Tai",60000));
		al.add(new Employee(3,"Mai",49000));
		al.add(new Employee(4,"Bai",30000));
		Stream<Employee>s=al.stream();
		Stream<Employee>s1=s.sorted(Comparator.comparing(Employee ::getSalary));
		Consumer<Employee>c=new Consumer<>()
		{
			public void accept(Employee e)
			{
				System.out.println(e.getId()+"\t\t"+e.getName()+"\t\t"+e.getSalary());
			}
		};
		s1.forEach(c);
	}
}
