/*8. Rearrange an array so that even numbers appear before odd numbers.

Input:
[1, 2, 3, 4, 5, 6]


Output:
[2, 4, 6, 1, 3, 5]*/
class Qs51
{
	public static void main(String[]args)
	{
		int arr[]={1, 2, 3, 4, 5, 6};
		int nums[]=new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
			nums[j++]=arr[i];
			}
	   }
	   for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2!=0)
			{
			nums[j++]=arr[i];
			}
	   }
	   for(j=0;j<nums.length;j++)
	   {
		   System.out.print(nums[j]+" ");
	   }
}
}