/*Q2. Find the Second Largest Element
Problem Statement: Given an ArrayList of integers, find the second-largest distinct element without using built-in sorting methods.
Input:
10 50 30 80 60 80
Output:
Second Largest: 60
*/

import java.util.*;
class Qs2
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10,50,30,80,60,80);
		int max=al.get(0);
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)>max)
				smax=max;
			    max=al.get(i);
		}
		
		System.out.println("Second largest: "+ smax);
	}
}