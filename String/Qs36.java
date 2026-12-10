class Qs36
{
	public static void main(String[]args)
	{
		String s="madam";
		int left=0;
		int right=s.length()-1;
		boolean ispalindrome=true;
		while(left<right)
		{
			if(s.charAt(left)!=s.charAt(right))
			{
				 ispalindrome=false;
				break;
			}
		}
		if(ispalindrome)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not palindrome ");
		}
	}
	
}