package com.in.irise;

public class PalindromeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=123,rev=0,s;
		int palindrome=num;
		while(num!=0)
		{
			s=num%10;
			rev=rev*10+s;
			num=num/10;
		}
		if(palindrome==rev)
		{
			System.out.println("It is Palindrome Number: "+palindrome);
		}
		else System.out.println("It is Not Palindrome Number: "+palindrome);
	}

}
