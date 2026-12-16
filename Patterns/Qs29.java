/*Q7. Find Pairs with Difference K
Input:
int[] arr = {1, 5, 3, 4, 2};
int k = 2;


Output:
1, 3
3, 5
2, 4*/

import java.util.*;
class Qs29
{
	public static void main(String[]args)
	{
		int[] arr = {5, 1, 9, 3, 8};
        int k = 2;
		int left=0;
		int right=arr.length-1;
		int min=Integer.MAX_VALUE;
		int diff=0;
		for(int i=0;i<arr.length;i++)
		{
			 diff=arr[left]-arr[right];
			if(diff<min)
			{
				diff=min;
			}
		}
		System.out.println(" Min Diff"+diff);
	}
}

			