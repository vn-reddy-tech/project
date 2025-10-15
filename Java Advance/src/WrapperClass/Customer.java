package WrapperClass;

public class Customer {
	
	private int value;
	
	public Customer(int value) {
		this.value = value;
	}
	
	public int getValue() {
		return value;
	}
	
	public void setValue(int value) {
		this.value = value;
	}
	
	public void increment() {
		value++;
	}
	
	public void decrement() {
		value--;
	}
	
	public void add(int num) {
		value += num;
	}
	
	public void sub(int num) {
		value -= num;
	}
	
	public String toString() {
	    return "CustomIntWrapper{value=" + value + '}';
	  }
	
	public static void main(String[] args) {
		Customer cus = new Customer(10);
		System.out.println("Initail value: " + cus);
		cus.increment();
		System.out.println("After Increment: " + cus);
	      cus.add(5);
	      System.out.println("After add 5: " + cus);
	      cus.sub(9);
	      System.out.println("After sub 9: " + cus);
	}

}
