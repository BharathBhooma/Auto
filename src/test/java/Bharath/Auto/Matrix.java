package Bharath.Auto;

public class Matrix {
	
	/*int abc [][]= {{1,2,3}, {2,3,4}, {5,6,7}};{
	for(int i=0;i<3;i++)//rows 
	{
		for(int j=0;j<3;j++) {
			System.out.print(abc[i][j] + " ");
		}
		System.out.println();
		
	}*/
	public static void main (String[] args) {
		//int k=2;
	int abc[][] = {{1, 2, 3}, {2, 3, 4}, {5, 6, 7}};

	for (int i = 0; i < 3; i++) { // rows
	    for (int j = 0; j < 3; j++) { // columns
	        System.out.print(abc[i][j] + " " );
	    }
	    System.out.println(" "); 
	    	
	    }
	    // move to next line after each row
	}
}

