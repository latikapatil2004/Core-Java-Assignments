/*1. Remove Duplicates from an ArrayList
Difficulty: Easy
Problem Statement
Given an ArrayList<Integer> containing duplicate elements, remove all duplicate values while preserving the order of their first occurrence.
Example
Input:
[10, 20, 10, 30, 20, 40]

Output:
[10, 20, 30, 40]*/
import java.util.*;
class Qs67
{
	public static void main(String[]args)
	{
		List<Integer>al=List.of(10, 20, 10, 30, 20, 40);
		LinkedHashSet<Integer>ls=new LinkedHashSet<>();
		for(int num:al)
		{
			ls.add(num);
		}
		System.out.println(ls);
	}
}