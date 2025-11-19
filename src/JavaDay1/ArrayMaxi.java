package JavaDay1;

public class ArrayMaxi {

	public static void main(String[] args) {
        int[] array = {10, 20, 5, 30, 15};

        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        System.out.println("Maximum element: " + max);
    }
}
