/*
40. Write a Java program to count total spaces in a string. Accept a sentence and 
count number of blank spaces. 
Input: Enter string: Java is easy 
Output: Total spaces are: 2 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs9
{
	public static void main(String[]args)
	{
		String s="Java is easy";
		int c=0;
        for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch==' ')
			{
				c++;
			}
		}
         System.out.println("total spaces are "+ c);		 
	}
}