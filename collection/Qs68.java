/*2. Merge Two Sorted ArrayLists
Difficulty: Easy–Medium
Problem Statement
Given two sorted ArrayList<Integer> objects, merge them into a single sorted ArrayList without using any built-in sorting method.
Example
Input:
List1 = [1, 3, 5]
List2 = [2, 4, 6]

Output:
[1, 2, 3, 4, 5, 6]*/

import java.util.*;
class Qs68
{
	public static void main(String[]args)
	{
		List<Integer>list1=List.of(1, 3, 5);
		List<Integer>list2=List.of(2, 4, 6);
		List<Integer>al=new ArrayList<>();
		int i=0;
		int j=0;
		while(i<list1.size() && j<list2.size())
		{
			if(list1.get(i)<list2.get(j))
			{
				al.add(list1.get(i));
				i++;
			}
			else
			{
				al.add(list2.get(j));
				j++;
		}
		}
	   while(i<list1.size())
	   {
		   al.add(list1.get(i));
				i++;
	   }
	   while(j<list2.size())
	   {
		   al.add(list2.get(j));
				j++;
	   }
	   System.out.println(al);
	}
}
