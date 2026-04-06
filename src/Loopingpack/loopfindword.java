package Loopingpack;

public class loopfindword {
	public static void main(String[] args) {
		
		String lesson = "A copper strip dipped into an aqueous solution of zinc sulphade in a breaker"+
				"the zinc and copper strips are extremely connected"+
				"once the key is closed the external dc power supply drives the elcctron to thr cathode"+
				"and at the same time pull thr electrons from the anode";
				
				String find = "solution";
				int count = 0;
				
				String word [] = lesson.split(" ");
						System.out.println("length ="+ word.length);
				for (int i = 0; i < word.length; i++) {
										
					if (word[i].equals(find)) {
						System.out.println("word found" + i);
						count++;
						System.out.println(count);
						System.out.println("number of vowels:" + count);
					}
						
					else
					
					count++;
					
				}
		}
	}


