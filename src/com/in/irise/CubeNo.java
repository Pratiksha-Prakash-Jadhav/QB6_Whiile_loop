package com.in.irise;

import java.util.Scanner;

public class CubeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Number: ");
		int num=sc.nextInt();
		
		int a=1;
		while(a<=num)
		{
			System.out.println(a*a*a);
			a++;
		}
	}

}
