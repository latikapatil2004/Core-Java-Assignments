/*Count vowels and consonants.*/


class Qs2
{
	public static void main(String[]args)
	{
		String s="aaisha";
		int v=0;
		int c=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch=='a' ||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			{
				v++;
			}
			else
			{
				c++;
			}
		}
		System.out.println("Vovelse:"+ v);
		System.out.println("consonants:"+ c);

	}
	
}