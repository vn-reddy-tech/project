package Generics;

class Box <T>{
	T value;


void set(T value) {
	this.value = value;
}

T get() {
	return value;
}

}



public class example {
	
	public static void main(String[] args) {
		
		Box<String> stringBox = new Box<>();
	    stringBox.set("Hello");
	    System.out.println("Value: " + stringBox.get());

	    // Create a Box to hold an Integer
	    Box<Integer> intBox = new Box<>();
	    intBox.set(50);
	    System.out.println("Value: " + intBox.get());
	    
	    Box<Double> DobBox = new Box<>();
	    DobBox.set(23.45);
	    System.out.println("Value: " + DobBox.get());
	}

}
