/*Assignment 8: Sort Employee Names Alphabetically
Description:
Create a list of employee names and sort them alphabetically.
Requirements:
Use sorted().
Sort names in alphabetical order.
Collect the result into a new list.
Input:
["Vikas", "Amit", "Sneha", "Rahul", "Priya"]
Expected Output:
["Amit", "Priya", "Rahul", "Sneha", "Vikas"]*/

import java.util.*;
import java.util.stream.*;
import java.util.function.*;
class Qs58
{
	public static void main(String[]args)
	{
		List<String>al=List.of("Vikas", "Amit", "Sneha", "Rahul", "Priya");
		Stream<String>s=al.stream();
		Stream<String>s1=s.sorted();
		Consumer<String>c=new Consumer<>()
		{
			public void accept(String str)
			{
				System.out.print(" "+str);
			}
		};
		s1.forEach(c);
	}
}