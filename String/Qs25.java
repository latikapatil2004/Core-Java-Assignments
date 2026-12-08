/*59. Write a Java program to find duplicate characters. Print characters appearing more 
than once. 
Input: Enter string: programming 
Output: Duplicate characters: r g m 
Input: Take input from user as shown above. 
Output: Display the result as shown above. 
Explanation: The program follows the logic described in the question. It processes the input according to the 
requirement and produces the expected output. Use appropriate loops, conditions, and string methods to 
achieve the desired result. */


import java.util.*;
class Qs25
{
   public static void main(String[]args)
   {
	   String s="programming";
	   HashMap<Character,Integer>map=new HashMap<>();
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
		  if(entry.getValue()>=2)
		  {
			  System.out.println(entry.getKey());
		  }
	  }
   }
}