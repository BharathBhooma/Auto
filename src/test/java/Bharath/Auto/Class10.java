package Bharath.Auto;

public class Class10 {

	public static void main (String[] args) {
		
		int[] a = {1, 2, 4, 5};
		int max = a[0];  // Step 1: start with the first number

		for (int num : a) { // Step 2: loop through the array
		    if (num > max) {
		        max = num;   // Step 3: update max if current number is bigger
		    }
		}

		System.out.println("Maximum value: " + max);
	}
}
