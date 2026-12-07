/*51. Write a Java program to replace space with underscore. Replace every space with '_' 
character. 
Input: Enter string: Java Program 
Output: Java_Program 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result.  */



class Qs15
{
	public static void main(String[]args)
	{
		String s="Java Program";
		String s1="";
		for(int i=0;i<s.length();i++)
		{
			char  ch=s.charAt(i);
			 if(ch==' ')
			 {
				 s1=s1+'_';
			 }
			 else
			 {
				 s1=s1+ch;
			 }
		}
		System.out.println(s1);
	}
}