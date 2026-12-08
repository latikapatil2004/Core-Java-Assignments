class Qs30
{
	public static void main(String[]args)
	{
		String s="abcabcabc";
		String s1="abc";
		int count=0;
		if(!s.contains(s1))
		{
			System.out.println("not found");
			
		}
		else
		{
			count++;
		}
		System.out.println("total "+count);		
	}
}