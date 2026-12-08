/*61. Write a Java program to find the longest word. Find words with maximum length. 
Input: Enter string: Java is very powerful 
www.techhubindia.org  •  9049361265 | 9175444433  •  Page 107 
GIRIS TECH HUB  |  JAVA BACKEND ASSIGNMENTS 
Output: Longest word: powerful 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs28
{
	public static void main(String[]args)
	{
		String s="Java is very powerful";
		String word[]=s.split(" ");
		String longest=word[0];
		for(int i=1;i<word.length;i++)
		{
			if(word[i].length()>longest.length())
			{
				longest=word[i];
			}
		}
		System.out.println("Longest word:"+longest);
	}
	
}