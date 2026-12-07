/*
38. Write a Java program to count total consonants in a string. Accept a string 
and count all consonants excluding vowels and spaces. 
Input: Enter string: programming 
Output: Total consonants are: 8 
103 ]
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired resul*/

class Qs7{
	public static void main(String[]args)
	{
		String s="programming";
		int c=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(!(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'))
			{
				c++;
			}
		}
		System.out.println("Total consonants:"+ c);
	
	}

}