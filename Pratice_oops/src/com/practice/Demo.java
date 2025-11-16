package com.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Demo 
{
	public static void main(String args[])
	{
		
		//1.even 
		List<Integer>nums = Arrays.asList(1,2,3,4,4);
		
		List<Integer>even = nums.stream().filter(n->n%2==0).collect(Collectors.toList());
		
		System.out.println(even);
		
		//2.square
		List<Integer>squ = nums.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(squ);
		
		//
		List<Integer>res = nums.stream().filter(n->n%2==0).map(n->n*n).collect(Collectors.toList());
		
		//
		nums.stream().filter(n->n>3).findFirst();
		//sum
		int sum = nums.stream().mapToInt(n->n).sum();
		//sum of even
		int sev = nums.stream().filter(n->n%2==0).mapToInt(Integer::intValue).sum();
		//max num
		int max = nums.stream().max(Integer::compare).orElseThrow();
		
		//
		List<Integer>num = nums.stream().distinct().toList();
		System.out.println(num);
		//
		List<Integer>rev = nums.stream().sorted(Comparator.reverseOrder()).toList();
		//
		List<Integer>list = nums.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(list);
		//
		Optional<Integer> second = nums.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		//
	
		String s = "i am dev";
		Map<String,Long>map = Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(x->x,Collectors.counting()));
		System.out.println(map);
		
		//
		String st = "madam";
		String re = " ";
		for(int i = st.length()-1;i>=0;i--)
		{
			re = re + st.charAt(i);
			if(st.equals(re))
			{
				System.out.println("palindrome");
			}
		}
		
		//
		
		
	}
}
