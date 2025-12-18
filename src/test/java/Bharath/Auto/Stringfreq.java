package Bharath.Auto;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Stringfreq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a =  "JAVA J223 J2EE";
		HashSet<Character> b = new HashSet<Character>();
		for(int i=0;i<a.length();i++) {
			b.add(a.charAt(i));
			
		}
		System.out.println(b);
	//	System.out.println(a.charAt(2));
		for(char i: b) {
			int k=0;
			for(int j=0;j<a.length();j++) {
				if(i==a.charAt(j))
					k++;
				
				
			}
			
		System.out.println(i + " " + k);
		}
	}

}
