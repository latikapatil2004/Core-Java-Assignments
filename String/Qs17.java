/*53. Write a Java program to count words in a string. Count the number of words 
separated by spaces. 
Input: Enter string: Java is powerful 
Output: Total words: 3 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result.*/


class Qs17
{
	public static void main(String[]args)
	{
	   String s="Java is powerful";
	   String[]words=s.split(" ");
	  System.out.println("Total words"+words.length);
	}
}