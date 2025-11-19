package JavaDay1;

public class Arrayreverse {

	public static void main(String[] args) {
        int[] array = {10, 20, 5, 30, 15};

        System.out.println("Array in reverse order:");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
    }
}
