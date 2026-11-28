/*Question 29: Rearrange the array so that even and odd numbers alternate. Assume the number of even and odd elements is equal.
Asked In Practice assignment
Input:
Array = [1, 2, 3, 4, 5, 6]

Output:
Array = [2, 1, 4, 3, 6, 5]*/
import java.util.*;
class Qs62
{
	public static void main(String[]args)
	{
		int arr[]={1, 2, 3, 4, 5, 6};
		List<Integer>even=new ArrayList<>();
		List<Integer>odd=new ArrayList<>();
		for(int num:arr)
		{
			if(num%2==0)
			{
				even.add(num);
			}
			else
			{
				odd.add(num);
			}
		}
		int result[]=new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length/2;i++)
		{
			result[j++]=even.get(i);
			result[j++]=odd.get(i);
		}
		for(int num:result)
		{
			System.out.print(num+" ");
		}
	}
}

	
		