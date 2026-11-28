import java.util.*;
class Qs57
{
	public static void main(String[]args)
    {
		int arr[]= {100, 4, 200, 1, 3, 2};
		Arrays.sort(arr);
		int count=1;
		int max=1;
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]-arr[i-1]==1)
			{
				count++;
			}
			else 
			{
				count=1;
			}
			 max=Math.max(max,count);
		}
		
		System.out.println("longest common subsequnece "+max);
	}
}
