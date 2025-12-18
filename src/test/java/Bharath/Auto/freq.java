package Bharath.Auto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class freq {

	public static void main (String[ ] args) {
		int a[] = {1,2,35,3,24,3,3,};
		
		
	//	ArrayList<Integer> ba =new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,));
		Set<Integer> set = new HashSet<>(Arrays.asList());
	//	System.out.println(set);
		for(int c :a)
			set.add(c);
		System.out.println(set);
		for (int i = 0; i < set.size(); i++) {
			int count =1;
			
			for(int j=0; j<a.length; j++) {
				if(set[i]==a[j])
				count++;	
			}
			System.out.println(a[i]+ " "+count);
			
		    
		}
	}
}

