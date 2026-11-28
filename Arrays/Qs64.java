/*Question 39: Write a program in java to find the smallest missing element from a sorted array?
Asked In Practice assignment
Input:
Array = [0, 1, 3, 4, 5, 6, 7, 9]

Output:
Smallest Missing Element = 2

Explanation:
Traverse the array and compare each element with its expected index value; the first mismatch indicates the missing number.*/


class Qs64
{
	public static void main(String[]args)
	{
		int arr[]={0, 1, 3, 4, 5, 6, 7, 9};
		int n=9;
		int sm=Integer.MAX_VALUE;
		boolean visited[]=new boolean[n+1];
		for(int i=0;i<arr.length;i++)
		{
			visited[arr[i]]=true;
			
		}
		for(int i=0;i<=n;i++)
		{
			if(!visited[i] && i<sm)
			{
				sm=i;
			}
		}
		System.out.println(sm);
	}
}