/*Q3. Count Even and Odd Numbers
Problem Statement: Given a Vector of integers, count how many elements are even and how many are odd.
Input:
10 15 20 25 30 35 40
Output:
Even Count: 4
Odd Count: 3
*/

import java.util.*;
class Qs3
{
	public static void main(String[]args)
	{
		Vector<Integer> v = new Vector<>(
    Arrays.asList(10, 15, 20, 25, 30, 35, 40));
		int e=0;
		int o=0;
		for(int i=0;i<v.size();i++)
		{
			if(v.get(i)%2==0)
			{
				e++;
			}
			else
			{
				o++;
			}
		}
		System.out.println("Even Count "+e );
		System.out.println("Odd Count "+o );
	}
}