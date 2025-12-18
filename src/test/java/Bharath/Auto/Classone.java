package Bharath.Auto;

public class Classone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String [] a = {"Ramaf", "Test", "Goodg", "No"};
		int max = a[0].length();
		//System.out.println(max);       ///max to find the max length
		
		for (int k=1;k<a.length;k++) {
			if(max< a[k].length())      //i for letters in the words
				                          //j for words
				max=a[k].length();
			
				
		}
		
		//System.out.println(max);
		
		for(int i=0;i<max;i++) {
		for (int j=0;j<a.length;j++) {
			
			if (i<a[j].length())
			
			System.out.print(a[j].charAt(i));     //   to get 0 we have user if statemejnt
			else {
				System.out.print("0");
			}
				
		}
		System.out.println(" ");
		}
	
	}
}




