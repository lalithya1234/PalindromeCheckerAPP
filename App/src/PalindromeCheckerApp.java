




class PalindroneCheckerApp{


    /*
     * Application entry point for UC3.
     * Accepts a string and checks whether it is a palindrome
     * by reversing it using a loop and comparing both strings.
     */
    public static void main(String[] args) {

        // Example input (you can change this value)
        String input = "madam";

        String reversed = "";

        // Reverse the string using loop (from last character to first)
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        // Compare original and reversed string
        if (input.equals(reversed)) {
            System.out.println(input + " is a Palindrome.");
        } else {
            System.out.println(input + " is NOT a Palindrome.");
        }
    }
}
