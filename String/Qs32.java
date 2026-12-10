/*79. Write a Java program to check string rotation. Check if one string is the rotation of 
another. 
Input: Enter string1: ABCD Enter string2: CDAB  
Output: String is rotation 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


class Qs32
{
	public static void main(String[]args)
	{
		String s1="ABCD";
		String s2="CDAB";
		String s3=s1.concat(s2);
		if(s3.contains(s2))
		{
			System.out.println("String is rotation");
		}
		else
		{
			System.out.println("not rotation");
		}
	}
}