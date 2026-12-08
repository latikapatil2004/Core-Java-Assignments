
import java.util.*;
public class Employee {
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	
}
class Qs21
{
	public static void main(String[]args)
	{
		Employee emp[]=new Employee[5];
		Employee e=new Employee();
		for(int i=0;i<emp.length;i++)
		{
			emp[i]=new Employee();
			Scanner sc=new Scanner(System.in);
			int id=sc.nextInt();
			String name=sc.nextLine();
			
			emp[i].setId(id);
			emp[i].setName(name);
			
		}
		for(int i=0;i<emp.length;i++)
		{
			System.out.println(e.getId()+"\t"+e.getName()+"\t");
		}
		
	}
}