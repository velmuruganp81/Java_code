package Loopingpack;

public class nestedloop1 {

			
		public static void nestedforloop1(){
		 for (int i = 1; i >= 5; i++) {
				 
			for (int j = 5; j >=i; j--) {
					System.out.print(j);
			}								
		//		for (int k = 1; k <=i; k++) {
			//	System.out.println();
		}
	}
	//	 }
			
		 public static void main(String[] args) {
			 nestedforloop1();
		 		
		}
	}