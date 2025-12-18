package Bharath.Auto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class stream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> number = Arrays.asList(1,2,3,4,2,4);
		List<Integer> distinct = number.stream().distinct().collect(Collectors.toList());
		System.out.println(distinct);
		
		
	}

}
