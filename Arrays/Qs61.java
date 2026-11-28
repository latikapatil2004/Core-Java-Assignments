/*Find the element occurring more than N/2 times*
*/


import java.util.*;
class Qs60
{
	public static void main(String[]args)
	{
		int arr[]={1, 2, 2, 3, 2, 1, 1, 1};
		int n=8;
		HashMap<Integer,Integer>map=new HashMap<>();
		for(int nums:arr)
		{
			if(map.containsKey(nums))
			{
				map.put(nums,map.get(nums)+1);
			}
			else
			{
				map.put(nums,1);
			}
		}
		System.out.println("lement occurring more than N/3 times ");
		for(Map.Entry<Integer,Integer>entry:map.entrySet())
		{
			if(entry.getValue()>n/3)
			{
				System.out.println(entry.getKey());
			}
		}
	}
}