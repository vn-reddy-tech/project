package WrapperClass;

public class Values {
	
	public static void main(String[] args) {
		Integer myInt = 90;
		Double myDouble = 50.8;
		Character myChar = 'A';
		
		int valueInt = myInt.intValue();
		double valuedouble = myDouble.doubleValue();
		char valuechar = myChar.charValue();
		
		System.out.println(valueInt);
		System.out.println(valuedouble);
		System.out.println(valuechar);
	}

}
