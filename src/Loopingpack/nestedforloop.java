package Loopingpack;



public class nestedforloop {
	
	
	public static void nestedforloop (){
	 for (int i = 1; i <= 5; i++) {
		 System.out.println();
		for (int j = 5; j >= i; j--) {
				System.out.print(" ");
		}								
			System.out.print(" ");
	}
}
		
	 public static void main(String[] args) {
		 nestedforloop();
	 		
	}
}
	