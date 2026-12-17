/*Q10. Merge Two Collections
Problem Statement: Given two ArrayLists, merge both collections into a third collection. Remove duplicate elements from the final result.
Input:
List 1: 10 20 30
List 2: 30 40 50
Output:
10 20 30 40 50
*/

import java.util.*;
class Qs9
{
	public static void main(String[]args)
	{
		List<Integer>List1=List.of(10,20,30);
        List<Integer>List2=List.of(30,40,50);
		LinkedHashSet<Integer>set=new LinkedHashSet<>();
		for(int num:List1)
		{
			set.add(num);
		}
		for(int num:List2)
		{
			set.add(num);
		}
		System.out.print(set);
	}
}