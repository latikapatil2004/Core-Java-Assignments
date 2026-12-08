/*68. Write a Java program to find the second largest character. Find the second 
highest ASCII character. 
Input: Enter string: dbca 
Output: Second largest character: c 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs29
{
	public static void main(String[]args)
	{
		String s="dbca";
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			int asccii=(int)(ch);
			if(asccii>max)
			{
				smax=max;
				max=asccii;
			}
			else if(asccii>smax && asccii!=max)
			{
				smax=(char)(asccii);
			}
		}
		System.out.println("Second max -->"+ (char)smax);
	}
}