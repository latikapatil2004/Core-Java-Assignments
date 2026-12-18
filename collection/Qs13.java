import java.util.*;

class Employee implements Comparable<Employee>
{
	private int id;
	private String name;
	private int run;
	public Employee()
	{
		
	}
	public Employee(int id,String name,int run)
	{
		this.id=id;
		this.name=name;
		this.run=run;
	}
	public int getId()
	{
		return id;
		
	}
	public String getName()
	{
		return name;
		
	}
	public int getRun()
	{
		return run;
		
	}
	public int compareTo(Employee e)
	{
		if(this.run>e.run)
		{
			return 1;
		}
		else if(this.run<e.run)
		{
			return -1;
		}
		else{
			return 0;
		}
	}
}
class Qs13

{
	public static void main(String[]args)
	{
		List<Employee> al=new ArrayList<>();
		al.add(new Employee(1,"sai",99));
		al.add(new Employee(2,"aai",89));
		al.add(new Employee(3,"mai",79));
		al.add(new Employee(4,"tai",19));
		al.add(new Employee(5,"qai",49));
		System.out.println("data before sorting");
		for(Employee emp:al)
			
			{
				System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getRun());
			}
			System.out.println("data After sorting");
			Collections.sort(al);
		for(Employee emp:al)
			
			{
				System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getRun());
			}
	}
}