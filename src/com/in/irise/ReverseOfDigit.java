package com.in.irise;

public class ReverseOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=123,rev=0,s;
		while(num!=0)
		{
			s=num%10;
			rev=rev*10+s;
			num=num/10;
		}
		System.out.println("Reverse Of Digit: "+rev);
	}

}
