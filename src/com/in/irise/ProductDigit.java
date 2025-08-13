package com.in.irise;

import java.util.Scanner;

public class ProductDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        int product = 1,number=45;
        int tempNumber = number; 

        while (tempNumber > 0) {
            int digit = tempNumber % 10;
            product =product* digit;            
            tempNumber /= 10;            
        }
        System.out.println("Given number is: "+number);
        System.out.println("The product of digits  is: " + product);
       
	}

}
