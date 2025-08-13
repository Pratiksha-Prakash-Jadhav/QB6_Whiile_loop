package com.in.irise;

public class GreatestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int greatest = -1,number=193;
        int tempNumber = Math.abs(number); 
        
        if(tempNumber==0)
        {
        	greatest=0;
        }
        else {
        while (tempNumber > 0) {
            int digit = tempNumber % 10;
            if(digit>greatest)     
            {
            	greatest=digit;
            }
            tempNumber=tempNumber/10;
        }
     }
        System.out.println("Given number is: "+number);
        System.out.println("The product of digits  is: " + greatest);
 
		
	}

}
