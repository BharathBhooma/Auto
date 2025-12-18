package Bharath.Auto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class class9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> grades = new HashMap<String, Integer>();
		//int min = 
		 grades.put("Alice", 85);
	        grades.put("Bob", 60);
	        grades.put("Charlie", 75);
	        grades.remove("Alice", 80);
	        
		if(grades.containsKey("Alice")){
			System.out.println("Bob's Grade:" + grades.get("Bob"));
			for(String b: grades.keySet())
			{
				System.out.println(b + " : " + grades.get(b));
			}
			System.out.println(grades.values());
			
			ArrayList<Integer> a = new ArrayList(grades.values());
			System.out.println(a);
			int min = a.get(0);
			//System.out.println(min);
			if(min>a.get(1))
				min=a.get(1);
			if(min>a.get(2))
			min=a.get(2);
				
			System.out.println(min);
			
			for(int i=0;i<a.size();i++) {
			if(min<a.get(i))
				min=a.get(i);
				
	
			
			}
			System.out.println(min);
		}

		
	}

}
