package WrapperClass;

public class ValueOfandConstructor {

	public static void main(String[] args) {
		
		int a = 5;
		double b = 56.78;
		
		Integer aObj = Integer.valueOf(a);
		Double bObj = Double.valueOf(b);
		
		System.out.println(aObj instanceof Integer);
		System.out.println(bObj instanceof Double);
	}
	
}
