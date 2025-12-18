package Bharath.Auto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Class12 {

	public static void main(String [] args) {
		String [] a = {"Ramaf", "Test", "Goodg", "No"};
	//	char [] c= {'a','e','i','o','u'};
		ArrayList <Character> b = new ArrayList<Character>(Arrays.asList('a','e','i','o','u'));
		System.out.println(b);
		 ArrayList<String> aList = new ArrayList<>();
		 System.out.println(b.contains('a'));
		
		 for(String d:a)  
		 {
			 int c=0;
			 for(int i=0;i<d.length();i++) 
			 {
				 
				 if(b.contains(d.charAt(i))) 
					 c++;
			//System.out.print(d.charAt(i)); 
			 }
			 System.out.print(d +" "+ (d.length() - c));
			 System.out.println(" ");
		 }
		 
	
/*		for (String str : b)
 *  {
			if(str.contains("s")) {
				aList.add(str);
			}
				
			
	
			}
		System.out.println(aList);
		}
	*/

	}}


