/*Assignment 3: Search for a Specific Element
Description:
Create a list of employee names and check whether a particular employee name exists in the list.
Requirements:
Use anyMatch().
Search for the employee named "Rahul".
Return a boolean result.
Input:
["Amit", "Rahul", "Sneha", "Priya", "Vikas"]
Expected Output:
Employee Rahul Found: true*/
 
import java.util.*;
import java.util.stream.*;

import java.util.function.*;
 class Qs56
 {
	 public static void main(String[]args)
	 {
		 List<String>al=List.of("Amit", "Rahul", "Sneha", "Priya", "Vikas");
		 Stream<String>s=al.stream();
		 Predicate<String> p=new Predicate<>()
		 {
			 public boolean test(String s1)
			 {
				   return s1.equals("Rahul");
			 }
		 };
		boolean result=s.anyMatch(p);
	    if(result)
		{
			System.out.println("Found ");
		}
		else
		{
			System.out.println("Not found ");
		}
	 }
	 
 }
	 
 