/*46. Write a Java program to count special characters. Count characters which are not 
alphabets and digits. 
Input: Enter string: java@123# 
Output: Special characters are: 2 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. 
*/


class Qs14
{
	public static void main(String[]args)
	{
		String s="java@123#";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(!((ch>='A' && ch<='Z')||(ch>='a' && ch<='z')||(ch>='0' && ch<='9')))
			{
				count++;
			}
		}
		System.out.println("Special characters are:"+count);
	}
}