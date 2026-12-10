/*78. Write a Java program to compress strings. Convert aaabb into a3b2. 
Input: Enter string: aaabbc 
Output: a3b2c1 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */



import java.util.*;
class Qs31
{
	public static void main(String[]args)
	{
		String s="aaabbc";
		LinkedHashMap<Character,Integer>map=new LinkedHashMap<>();
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(map.containsKey(ch))
			{
				map.put(ch,map.get(ch)+1);
			}
			else
			{
				map.put(ch,1);
			}
		}
		for(Map.Entry<Character,Integer>entry:map.entrySet())
		{
			System.out.print(entry.getKey()+""+entry.getValue());
		}
	}
}