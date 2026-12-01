/*3. Find the Second Largest Element
Difficulty: Medium
Problem Statement
Given an ArrayList<Integer>, find the second largest unique element. If it does not exist, print an appropriate message.
Example
Input:
[12, 45, 67, 45, 89, 89]
Output:
67*/
import java.util.*;
class Qs70
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(12, 45, 67, 45, 89, 89);
		int max=al.get(0);
		int sm=Integer.MIN_VALUE;
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)>max)
			{
			max=al.get(i);
			}
		}
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)<max && al.get(i)>sm)
			{
			sm=al.get(i);
			}
			
		}
		if(sm==Integer.MIN_VALUE)
		{
		System.out.println("Not exist");
		}
		else
		{
			System.out.println("Second largest:"+sm);
		}
	}
}