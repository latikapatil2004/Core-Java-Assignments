/*36. Write a Java program to count total characters in a given string. Accept a string 
from the user and calculate the total number of characters present in it (including 
spaces). 
Input: Enter string: Hello World 
Output: Total characters are: 11 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs6
{
	public static void main(String[]args)
	{
		String s="Hello World";
		String s1="";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			s1=s1+ch;
			count++;
		}
		System.out.println("Total characters :"+s1.length());
	}
}