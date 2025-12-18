package practice;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

public class vowels {

	public static void main(String[] args) {
		
		String [] a = {"Ramafd", "Test", "Nest", "Good"};
		int max= a[0].length();
		if(max<a.length)
			max=a.length;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				System.out.print(a[j].charAt(i) + " ");
			}
		
			System.out.println(" ");
		}
			
	}

}

