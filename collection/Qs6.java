/*Q6. Reverse Collection Elements
Problem Statement: Given a Vector of integers, reverse the elements without creating another collection.
Input:
10 20 30 40 50
Output:
50 40 30 20 10
*/

import java.util.*;
class Qs6
{
	public static void main(String[]args)
	{
		Vector<Integer>v=new Vector<>(Arrays.asList(10,20,30,40,50));
		int left=0;
		int right=v.size()-1;
		while(left<right)
		{
			int temp=v.get(left);
			v.set(left,v.get(right));
			v.set(right,temp);
		left++;
		 right--;
		}
	     
		 for(int i=0;i<v.size();i++)
		 {
			 System.out.println(v.get(i));
		 }
	}
	
}
