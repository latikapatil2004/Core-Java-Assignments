/*Q8. Move All Zeros to the End
Problem Statement: Given an ArrayList, move all zero elements to the end without changing the relative order of non-zero elements.
Input:
0 10 0 20 30 0 40
Output:
10 20 30 40 0 0 0
*/

import java.util.*;
class Qs7
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(0,10,0,20,30,0,40);
		List<Integer>list=new ArrayList<>(al.size());
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)!=0)
			{
				list.add(al.get(i));
			}
		}
		while(list.size()<al.size())
		{
			list.add(0);
		}
		System.out.println(list);
	}
}