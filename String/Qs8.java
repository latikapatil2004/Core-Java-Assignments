/*39. Write a Java program to count total digits in a string. Accept a string containing 
characters and numbers and count how many digits are present. 
Input: Enter string: abc123xyz45 
Output: Total digits are: 5 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs8
{
	public static void main(String[]args)
	{
		String s="abc123xyz45";
		int c=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='0' && ch<='9')
			{
				c++;
			}
		}
		System.out.println("Total digits are "+ c);
	}
}