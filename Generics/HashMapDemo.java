package Generics;
import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // Insert elements
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // Access value using key
        System.out.println(map.get(1));

        // Display all elements
        System.out.println(map);
    }
}