package com.in.irise;

public class SumOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=123,sum=0,a;
		while(num!=0)
		{
			a=num%10;
			sum=sum+a;
			num=num/10;
			
		}
		System.out.println("Sum og Digit: "+sum);
	}

}
