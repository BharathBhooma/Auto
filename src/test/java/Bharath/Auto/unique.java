package Bharath.Auto;

import java.util.ArrayList;

public class unique {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,1,1,2,3,1,2,4,3,4,5};
		ArrayList<Integer> ab = new ArrayList<Integer>();
		
		for(int i=0;i<a.length;i++) {
			int k=0;
		if(!ab.contains(a[i])) 
			
		{
			ab.add(a[i]);
			k++;
			for (int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					k++;
				}
			}
			System.out.println(a[i]);
			System.out.println(k);
			if(k==2) {
				System.out.println(a[i] + "is a unique number");
				
			}
		}
		
		}
		
		
	}

}
