/*58. Write a Java program to remove all spaces. Remove spaces manually. 
Input: Enter string: Java is easy 
Output: Javaiseasy 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */
 
 
 
class Qs23
{
	public static void main(String[]args)
	{
		String s="Java is easy";
		String s1="";
		for(int i=0;i<s.length();i++)
		{
		char ch=s.charAt(i);
			if(ch!=' ')
				s1=s1+ch;
		}
		System.out.println(s1);
	}
}