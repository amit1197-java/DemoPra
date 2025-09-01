package com.praoop;

import java.util.Scanner;

public class Demo

{
	public static void main(String args[])
	
	{
		Scanner scanner = new Scanner(System.in);
		
		String input = scanner.nextLine();
		
		if(ispalindrome(input))
		{
			System.out.print(input+"palindrome");
		}
		
		else
		{
			System.out.print(input+"not palindrome");
		}
	}
	

	
	public static boolean ispalindrome(String str)
	{
		str = str.replaceAll("[a-zA-z0-9]", "".toLowerCase());
		
		int one = 0;
		
		int two = str.length()-1;
		
		while(one<two)
		{
			if(str.charAt(one)!=str.charAt(two))
			{
				return false;
			}
			
			one ++;
			two--;
			
			}
		
		
		
		return true;
		
	}

}

//