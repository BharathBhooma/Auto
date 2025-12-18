package Bharath.Auto;

public class Traverse {
	
	public static void main(String[] args) {
		
		int abc[][] = {{1,4,5}, {2,3,6}, {7,8,9}};
		int min =abc [0][0];
		
		for(int i=0;i<3;i++) {  //rows
			for(int j=1;j<3;j++) {   //coloumns
				if(abc[i][j]<min) {
					min=abc[i][j];
				}
				
				//System.out.println(abc[i][2]);
				
				
			}
			
			
		}
		System.out.print(min);
			
		}
		
		
	

}
