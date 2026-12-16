class Qs27
{
	public static void main(String[]args)
	{
		int[] arr = {2, 7, 11, 15};
        int target = 9;
		int sum=0;
		int left=0;
		int right=arr.length-1;
		for(int i=0;i<arr.length;i++)
		{
			sum=arr[left]+arr[right];
			if(sum==target)
			{
				System.out.print(arr[left]+","+arr[right]);
				break;
			}
			else if(sum>target)
			{
				right--;
			}
			else{
				left++;
			}
		}
	}
}