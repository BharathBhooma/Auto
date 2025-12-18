package Bharath.Auto;

public class Freqs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int []a = {1,2,12,3,1,2,3};
		int min =  ;
		
		for(int i=0;i<a.length;i++) {
			int k=1;
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j])
					k++;
				
			}
			
			System.out.println(a[i]+" "+k);
		}
		
	}

}
