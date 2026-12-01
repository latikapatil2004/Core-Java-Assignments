import java.util.*;
class Qs69
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10, 20, 10, 30, 20, 40);
		List<Integer>result=new ArrayList<>();
		for(int num:al)
		{
			if(!result.contains(num))
			{
				result.add(num);
			}
		}
		System.out.println(result);
	}
}