package CoreJava;

public class constructorDemo {

	public constructorDemo(int a, int b)
	{
		int c =a-b;
		System.out.println(c);
	}
		
		public static void main(String[] args) {
			
			constructorDemo cd = new constructorDemo(5,5);
	cd.toString();
	//	System.out.println(t);
		
	}
}
