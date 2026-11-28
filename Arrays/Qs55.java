class Qs54
{
	public static void main(String[]args)
	{
		int arr[]={2, 3, 10, 6, 4, 8, 1};
		int diff=0;
		int max=Integer.MIN_VALUE;
		for(int i=1;i<arr.length;i++)
		{
			diff=0;
			if(arr[i]>arr[i-1])
			{
				diff=arr[i]-arr[i-1];
			}
		
		if(diff>max)
		{
			max=diff;
		}
		}
		System.out.println("maximum diffrnecce "+max);
	}
}