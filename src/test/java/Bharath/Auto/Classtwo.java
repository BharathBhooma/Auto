package Bharath.Auto;

public class Classtwo {
	
	public static void main (String[] args) {
		String S = "";
		String [] a = {"Raman", "T", "Goods"};
	
			int maxLength = 0;      
		for(int i=0; i<a.length;i++) {
			if (S.length()<a[i].length()) {
				S=a[i];
			}	
		}
		maxLength = S.length();
		for (int i=0;i<maxLength-1;i++) {
			for(int j=0;j<a.length;j++) {
				if ((a[j].length() < maxLength) && (i>=(a[j].length()))) {
					System.out.print(0+" ");
					
				}
				System.out.print(a[j].charAt(i) + "");
			}
			System.out.println("");
		}
	}
}


