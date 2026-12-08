/*57. Write a Java program to remove all vowels. Remove vowels and print remaining 
string. 
Input: Enter string: education 
Output: dctn 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */





class Qs22
{
	public static void main(String[]args)
	{
		String s="education";
		String s1="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(!(ch=='a' ||ch=='e'||ch=='i'||ch=='o'||ch=='u'))
				s1+=ch;
		}
		System.out.print(s1);
	}
}