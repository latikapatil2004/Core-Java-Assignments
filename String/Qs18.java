/*54. Write a Java program to copy one string into another. Copy characters manually 
into another string. 
Input: Enter string: Hello 
Output: Copied string: Hello 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. 
*/


class Qs18
{
	public static void main(String[]args)
	{
		String s="Hello";
		String s1="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			s1+=ch;
		}
		System.out.println(s);
	}
}