package Bharath.Auto;

import java.util.HashMap;
import java.util.Map.Entry;

import org.apache.commons.math3.random.ValueServer;

public class Class11 {

	public static void main (String [] args) {
		HashMap <String,Integer> fruit = new HashMap <String,Integer>();
		fruit.put("Apple", 50);
		fruit.put("Banana", 30);
		fruit.put("Cucumber", 40);
		System.out.println(fruit.get("Cucumber"));
		//System.out.println("Banana" + fruit.get();
		for(String key : fruit.keySet()) {
			if(fruit.get(key)==40) {
				System.out.println(key);
			}}
		if (fruit.containsKey("Cucumber")) {
            System.out.println("Cucumber's value is: " + fruit.get("Cucumber"));  // Output: 40
        }
	}
}

		
		
	
		
		
		


