package JavaDay1;

public class ArraySum {

	public static void main(String[] args) {
        int[] array = {10, 20, 5, 30, 15};

        int add = 0;
        for (int i = 0; i < array.length; i++) {
            add += array[i];
        }

        System.out.println("Sum of all elements: " + add);
    }
}
