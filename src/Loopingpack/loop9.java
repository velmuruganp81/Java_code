package Loopingpack;

public class loop9 {
		    public static void main(String[] args) {
	        int num = 56789;  
	        int reversed = 0;				////reverse order

	        while (num != 0) {
	            int digit = num % 10;       
	            reversed = reversed * 10 + digit;
	            num = num / 10;             
	        }

	        System.out.println( reversed);
	    }
	}


