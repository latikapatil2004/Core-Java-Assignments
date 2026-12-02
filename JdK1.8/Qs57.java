/*Assignment 7: Sort Numbers in Descending Order
Description:
Create a list of integers and sort the elements in descending order.
Requirements:
Use sorted().
Use Comparator.reverseOrder().
Collect the result into a new list.
Input:
[15, 45, 10, 60, 30, 20]
Expected Output:
[60, 45, 30, 20, 15, 10]*/
import java.util.*;
import java.util.stream.*;

class Qs57
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(15, 45, 10, 60, 30, 20);
		Stream<Integer>s=al.stream();
		Stream<Integer>s3=s.sorted(Comparator.reverseOrder());
		List<Integer>list=s3.collect(Collectors.toList());
		System.out.println(list);
	}
}