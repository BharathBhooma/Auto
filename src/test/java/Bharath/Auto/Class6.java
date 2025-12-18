package Bharath.Auto;

import java.util.ArrayList;

public class Class6 {

	public static void main (String[] args) {
		int a[] = {1,2,35,3,24,3,3,};
		ArrayList<Integer> ba =new ArrayList<Integer>();
		for(int i=0;i<a.length; i++) {
			
			if(a[i]%2==0) {
			//	System.out.print(a[i] + " ");
				System.out.print(a[i] * a[i] + " ");
			}
	else {		
		System.out.print(a[i] + " ");
		}
	
	}
}}