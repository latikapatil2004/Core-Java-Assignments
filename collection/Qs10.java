/*Q11. Find Missing Numbers
Problem Statement: Given an ArrayList containing numbers from 1 to N with some missing values, identify all missing numbers.
Input:
N = 10
Elements: 1 2 4 6 7 10
Output:
Missing Elements: 3 5 8 9
*/




import java.util.*;
class Qs10
{
	public static void main(String[]args)
	{
		int n=10;
		List<Integer>al=List.of(1,2,4,6,7,10);
		List<Boolean>list=new ArrayList<>();
		for(int i=0;i<=n;i++)
		{
			list.add(false);
		}
		
		for(int i=0;i<al.size();i++)
		{
			list.set(al.get(i),true);
		}
		
		for(int i=1;i<=n;i++)
		{
			if(!list.get(i))
			{
				
				System.out.println(i);
			}
		}
		
		
	}
}