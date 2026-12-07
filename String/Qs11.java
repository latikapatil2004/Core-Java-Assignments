/*
42. Write a Java program to convert string into lowercase without using inbuilt 
function. Accept a string and convert uppercase letters into lowercase using logic. 
Input: Enter string: HELLO 
Output: Lowercase string: hello 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */

class Qs11
{
	public static void main(String[]args)
	{
		String s="HELLO";
		for(int i=0;i<s.length();i++)
		{
		  char ch=s.charAt(i);
		if(ch>='a'||ch<='z')
		{
			ch=(char)(ch+32);
		}	
         System.out.print(ch);		
		}
	}
}