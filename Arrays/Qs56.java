/*int[] arr = {2, 7, 11, 15, 3, 6};
int target = 9;*/
import java.util.*;
class Qs56
{
	public static void main(String[]args)
	{
		int arr[]={2, 7, 11, 15, 3, 6};
		int target=9;
		HashSet<Integer>set=new HashSet<>();
		
		for(int i=0;i<arr.length;i++)
		{
			int complement=target-arr[i];
			if(set.contains(complement))
			{
				System.out.println(complement+","+arr[i]);
			}
			set.add(arr[i]);
		}
	}
}