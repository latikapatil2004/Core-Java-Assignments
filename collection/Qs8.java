/*Q9. Find Common Elements
Problem Statement: Given two ArrayLists, find all common elements between them. Display each common element only once.
Input:
List 1: 10 20 30 40 50
List 2: 30 40 60 70 10
Output:
Common Elements: 10 30 40
*/

import java.util.*;
class Qs8
{
	public static void main(String[]args)
	{
		List<Integer>List1=List.of(10 ,20, 30, 40, 50);
		List<Integer>List2=List.of(30,40,60,70,10);
		for(int i=0;i<List1.size();i++)
		{
			if(List1.contains(List2.get(i))
			{
				System.out.println(List1.get(i));
			}
		}

	}
}