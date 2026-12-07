/*43. Write a Java program to reverse a string. Accept a string and print it in reverse order. 
Input: Enter string: coding 
Output: Reversed string: gnidoc 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */



class Qs12
{
	public static void main(String[]args)
	{
		
		StringBuilder sb=new StringBuilder("coding");
		System.out.println(sb.reverse());
	
	}
}