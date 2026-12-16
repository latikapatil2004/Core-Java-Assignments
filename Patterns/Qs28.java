import java.util.*;
class Qs28{
	public static void main(String[]args)
	{
		int[] arr = {-2, 1, 3, -1, 2, -3};
		 Arrays.sort(arr);
        
		int sum=0;
		int left=0;
		int right=arr.length-1;
		while(left<right)
		{
			sum=arr[left]+arr[right];
			if(sum==0)
			{
				System.out.println(arr[left]+ "," +arr[right] + "=0");
			
			
			left++;
			right--;

			}
			else if(sum<0)
			{
				
				left++;
			}
			else{
				right--;
			}
		}
	}
}