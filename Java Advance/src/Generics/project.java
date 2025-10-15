package Generics;

	
	import java.util.*;

	class DataStorage<T> {
	    private Map<Integer, T> storage = new HashMap<>();
	    private int idCounter = 1;

	    // Add new item and return generated ID
	    public int addItem(T item) {
	        storage.put(idCounter, item);
	        return idCounter++;
	    }

	    // Retrieve item by ID
	    public T getItem(int id) {
	        return storage.get(id);
	    }

	    // Update item by ID
	    public void updateItem(int id, T item) {
	        storage.put(id, item);
	    }

	    // Delete item by ID
	    public void deleteItem(int id) {
	        storage.remove(id);
	    }

	    // Generic search by keyword in toString (simple example)
	    public List<T> search(String keyword) {
	        List<T> result = new ArrayList<>();
	        for (T item : storage.values()) {
	            if (item.toString().contains(keyword)) {
	                result.add(item);
	            }
	        }
	        return result;
	    }
	}

	// Sample entity classes
	class User {
	    String name;
	    int age;
	    
	    User(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    public String toString() {
	        return "User{name='" + name + "', age=" + age + "}";
	    }
	}

	class Product {
	    String productName;
	    double price;

	    Product(String productName, double price) {
	        this.productName = productName;
	        this.price = price;
	    }

	    public String toString() {
	        return "Product{productName='" + productName + "', price=" + price + "}";
	    }
	}

	public class project {
	    public static void main(String[] args) {
	        DataStorage<User> userStorage = new DataStorage<>();
	        int userId1 = userStorage.addItem(new User("Zoro", 30));
	        int userId2 = userStorage.addItem(new User("Bob", 25));

	        DataStorage<Product> productStorage = new DataStorage<>();
	        int productId1 = productStorage.addItem(new Product("Laptop", 999.99));
	        int productId2 = productStorage.addItem(new Product("Smartphone", 499.49));

	        System.out.println(userStorage.getItem(userId1));              // User{name='Alice', age=30}
	        System.out.println(productStorage.search("Laptop"));            // [Product{productName='Laptop', price=999.99}]

	        userStorage.updateItem(userId2, new User("Luffy", 26));
	        System.out.println(userStorage.getItem(userId2));              // User{name='Bob', age=26}

	                // null
	    }
	}



