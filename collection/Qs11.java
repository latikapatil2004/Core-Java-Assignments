/*Q12. Rotate Collection Elements
Problem Statement: Given an ArrayList, rotate all elements to the right by K positions.
Input:
Elements: 10 20 30 40 50
K = 2
Output:
40 50 10 20 30
*/

import java.util.*;
class Qs11
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10,20,30,40,50);
		int k=2;
		List<Integer>list=new ArrayList<>();
		for(int i=k+1;i<al.size();i++)
		{
			list.add(al.get(i));
		}
		for(int i=0;i<=k;i++)
		{
			list.add(al.get(i));
		}
		System.out.println(list);
	}
}