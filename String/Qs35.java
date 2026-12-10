class Qs34
{
	public static void main(String[]args)
	{
	int arr[]={1,2,4,6,8,9};
	int target=11;
	int left=0;
	int sum=0;
	int right=arr.length-1;
	for(int i=0;i<arr.length;i++)
	{
		 sum=arr[left]+arr[right];
		if(sum==target)
		{
			System.out.println(left+","+right);
			return;
		}
		else if(sum<target)
		{
			left++;
		}
		else{
			right--;
		}
		
	}
}
}