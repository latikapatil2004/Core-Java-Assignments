/*52. Write a Java program to print ASCII values of characters. Print ASCII value of every 
character. 
Input: Enter string: AB 
Output: A = 65 B = 66 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs16
{
	public static void main(String[]args)
	{
		String s="AB";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			int ascii=(int)(ch);
			 System.out.print(ch + " = " + ascii + " ");
		}
	}
}