package JavaDay1;

public class CheckPalindrome {
	public static void main(String[] args) {
        String input = "sudus"; 
        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        if (input.equals(reversed)) {
            System.out.println(" Palindrome \n " + reversed);
        }
        else {
            System.out.println("Not Palindrome" + reversed);
        }
    }
}
