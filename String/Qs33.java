/*uestion 82: Remove consecutive duplicates
Input:
aaabbccdaa


Output:
abcda*/



class Qs33
{
	public static void main(String[]args)
	{
		String s="aaabbccdaa";
		String result="";
		for(int i=0;i<s.length();i++)
		{
			
			if(i==0 ||s.charAt(i)!=s.charAt(i-1))
			{
				result=result+s.charAt(i);
			}
		}
		System.out.println(result);
	}
}