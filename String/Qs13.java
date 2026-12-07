/*45. Write a Java program to print each character on new line. Accept a string and 
display each character separately. 
Input: Enter string: Java 
Output: J a v a 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs13
{
	public static void main(String[]args)
	{
		String s="Java";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			System.out.print(" "+ch);
		}
	}
}