package com.practice;

import java.util.stream.Collectors;

public class Prime 
{
	public static void main(String args[])
	{
		int num = 29;
		boolean flag = false;
		
		if(num==0 | num==1)
		{
			flag = true;
		}
		
		for(int i =2;i<num%2;i++)
		{
			if(num%i==0)
			{
				flag = true;
				break;
			}
		}
		
		if(!flag)
		{
			System.out.println(num+"is prime");
		}
		else
		{
			System.out.println(num+"is not prime");
		}
	}
}


	
