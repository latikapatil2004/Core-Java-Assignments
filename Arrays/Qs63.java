/*Question 28: Write a java program to find the union array of two unsorted arrays.
Asked In Practice assignment
Input:
Array1 = [1, 2, 3]
Array2 = [2, 3, 4, 5]

Output:
Union Array = [1, 2, 3, 4, 5]

Explanation:
Combine both arrays and remove duplicate elements so that each value appears only once.*/

import java.util.*;
class Qs63
{
	public static void main(String[]args)
	{
		int nums1[] ={1, 2, 3};
	int nums2[]= {2, 3, 4, 5};
	TreeSet<Integer>set=new TreeSet<>();
	   for(int num:nums1)
	   {
		set.add(num);
	   }
	   for(int num:nums2)
	   {
		set.add(num);
	   }
	   for(int num:set)
	   {
		   System.out.print(num+" ");
	   }

	}
}