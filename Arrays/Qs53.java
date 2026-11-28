/*18. Rearrange an array based on the frequency of elements.

Input:
[2, 3, 2, 4, 3, 2, 5]


Output:
[2, 2, 2, 3, 3, 4, 5]*/
import java.util.*;
class Qs53
{
	public static void main(String[]args)
	{
		int arr[]={2, 3, 2, 4, 3, 2, 5};
		HashMap<Integer,Integer>map=new HashMap<>();
		for(int i=0;i<arr.length;i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i],map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i],1);
			}
		}
		for(Map.Entry<Integer,Integer>entry:map.entrySet())
		{
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
	}
}