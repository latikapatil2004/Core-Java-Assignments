/*Q1. Remove Duplicate Elements
Problem Statement: Given a Vector containing integer elements, remove all duplicate elements while maintaining the original insertion order.
Input:
10 20 30 10 40 20 50
Output:
10 20 30 40 50
Constraint: Do not change the original order of unique elements.
*/


import java.util.*;
class Qs1
{
	public static void main(String[]args)
	{
		Vector<Integer>v=new Vector<>();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(10);
		v.add(40);
		v.add(20);
		v.add(50);
		LinkedHashSet<Integer>ls=new LinkedHashSet<>();
		for(int i=0;i<v.size();i++)
		{
			ls.add(v.get(i));
		}
		System.out.print(ls);
		
	}
}