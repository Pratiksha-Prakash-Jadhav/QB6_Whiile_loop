package com.in.irise;

import java.util.Scanner;

public class NaturalNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Number: ");
		int n=sc.nextInt();
		int a=1;
		while(a<=n)
		{
			System.out.println(a);
			a++;
		}
		
		System.out.println("Even Number: ");
		int b=1;
		while(b<=n)
		{
			if(b%2==0)
				System.out.println(b);
			b++;
		}
		
		System.out.println("Odd Number: ");
		int c=1;
		while(c<=n)
		{
			if(c%2!=0)
			System.out.println(c);
			c++;
		}
	}

}
