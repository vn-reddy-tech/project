package Generics;

class TwoDataType<T, P>{
	T value;
	P Value;
	
	void set(T value, P Value) {
		this.value = value;
		this.Value = Value;
	}
	
	 T get()  {
		return value;
	}
	
	P Get() {
		return Value;
	}
}

public class TwoDataTypes {
	
	public static void main(String[] args) {
		TwoDataType<String, Integer> box = new TwoDataType <>();
		
		box.set("OnePiece", 1133);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Naruto", 900);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Dargon-ball", 930);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Bleach", 700);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Gintama", 500);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Fairy-tail", 370);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());

		box.set("Demon Slayer", 70);
		System.out.printf("Anime: %-15s | Episodes: %4d\n", box.get(), box.Get());





		
	}

}
