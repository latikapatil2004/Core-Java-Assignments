/*Find duplicate characters in a string.*/

import java.util.*;
class Qs3{
	public static void main(String[]args)
	{
		String s="aaawwccvdfg";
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
				System.out.println(entry.getKey().remove());
			}
		}
	
	}
}