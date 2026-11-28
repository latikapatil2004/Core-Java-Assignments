class Qs59
{
	public static void main(String[]args)
	{
		
	int arr[]={10,20,30,40,50,60,70,80,90};
	int left=0;
	int mid=0;
	int right=arr.length-1;
	int tsrget=70;
	while(left<=right)
	{
		mid=(left+right)/2;
		if(arr[mid]==tsrget)
		{
			System.out.println("Target found at index :"+mid);
			break;
		}
		else if(arr[mid]<tsrget)
		{
			left=mid+1;
			
		}
		else{
			right=mid-1;
		}
	}
	
	}
}