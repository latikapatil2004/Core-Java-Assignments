/*Q5. Find First and Last Occurrence
Problem Statement: Given an ArrayList containing duplicate values, find the first and last occurrence of a specified element.
Input:
10 20 30 20 40 20 50
Search: 20
Output:
First Index: 1
Last Index: 5
*/

import java.util.*;
class Qs5
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10,20,30,20,40,20,50);
		int search=20;
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)==search)
			{
				System.out.println("First Index:"+ i);
				break;
			}
		}
		for(int i=al.size()-1;i>=0;i--)
		{
			if(al.get(i)==search)
			{
				System.out.println("Last Index:"+ i);
				break;
			}
		}
		
	}
}