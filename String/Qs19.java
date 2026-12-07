/*56. Write a Java program to find the frequency of a character. Count how many times 
a character appears. 
Input: Enter string: banana Enter character: a 
Output: Frequency is: 3 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result.*/

class Qs19
{
	public static void main(String[]args)
	{
		String s="banana";
		char ch1='a';
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch==ch1)
			{
				count++;
			}
		}
		System.out.println("Frequency is:"+count);
	}
}