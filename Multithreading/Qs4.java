/*Q4. Search an Element
Problem Statement: Given an ArrayList and a search element, determine whether the element exists. If found, display its first index.
Input:
10 20 30 40 50
Search: 30
Output:
Element Found
Index: 2*/


import java.util.*;
class Qs4
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10,20,30,40,50);
		int index=-1;
		int search=30;
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)==search)
			{
				index=i;
				break;
			}
		}
		if(index!=-1)
		{
			System.out.println("Element found \nindex:"+index);
		}
		else
		{
			System.out.println("Not found");
		}
	}
}
