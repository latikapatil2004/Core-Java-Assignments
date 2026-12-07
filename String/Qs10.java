/*41. Write a Java program to convert string into uppercase without using inbuilt 
function. Accept a string and convert lowercase letters into uppercase using ASCII 
logic. 
Input: Enter string: java 
Output: Uppercase string: JAVA 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */




class Qs10
{
	public static void main(String[]args)
	{
		String s="java";
		for(int i=0;i<s.length();i++)
		{
		  char ch=s.charAt(i);
		if(ch>='a'||ch<='z')
		{
			ch=(char)(ch-32);
		}	
         System.out.print(ch);		
		}
		
	}
}