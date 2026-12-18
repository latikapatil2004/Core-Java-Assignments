
/*Q20. Insert Elements During Traversal
Problem Statement: Given a Vector, use ListIterator to insert 100 immediately after every occurrence of 20.
Input:
10 20 30 20 40
Output:
10 20 100 30 20 100 40
*/
import java.util.*;
class Qs12
{
	public static void main(String[]args)
	{
		Vector<Integer>v=new Vector<>();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		ListIterator<Integer>ls=v.Listiterator();
		for(ls.hasNext())
		{
			int num=ls.next();
			if(num==20)
			{
				ls.add(100);
			}
		}
		System.out.println(ls);
	}
}