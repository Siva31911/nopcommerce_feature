package JavaDay1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapExample {

    public static void main(String[] args) {

        System.out.println("1. Student Names with Roll Numbers:");
        HashMap<Integer, String> students = new HashMap<>();

        students.put(1, "Siva");
        students.put(2, "Prakash");
        students.put(3, "Sp");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        System.out.println("\n Retrieving all keys:");
        Set<Integer> rollNumbers = students.keySet();
        System.out.println("Roll Numbers: " + rollNumbers);

    }
}
