package com.in.irise;

import java.util.Scanner;

public class SumOf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Number: ");
		int n=sc.nextInt();
		int a=1,sum=0;
		while(a<=n)
		{
			sum=sum+a;		
			a++;
		}
		System.out.println("Sum of All Natural Number:"+sum);
		
		int b=1,sum1=0;
		while(b<=n)
		{
			if(b%2==0)
			sum1=sum1+b;
			b++;
		}
		System.out.println("Sum of all Even number: "+sum1);
		
		int c=1,sum2=0;
		while(c<=n)
		{
			if(c%2!=0)
				sum2=sum2+c;
			c++;
		}
		System.out.println("Sum of All Odd Number: "+sum2);
		
	}

}
