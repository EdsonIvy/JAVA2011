import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class JAVA2011 {

    public static void main(String[] args) {
        // use of Stack to store opening symbols: (, {, [
        Stack<Character> stack = new Stack<>();
        Scanner input = null;

        try {
            if (args.length == 1) {
                // Read from file
                File file = new File(args[0]);
                input = new Scanner(file);
            } else {
                // Read from console
                System.out.println("Welcome to JAVA!");
                input = new Scanner(System.in);
            }

            while (input.hasNextLine()) {
                String line = input.nextLine();
                
                // Go through each individual character in the line
                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);

                    // If it’s an similar symbol, push it onto the stack
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    } 
                    // check if the symbols are similar, it checks if the symbols matches
                    else if (ch == ')' || ch == '}' || ch == ']') {
                        if (stack.isEmpty() || !isMatchingPair(stack.pop(), ch)) {
                            System.out.println("Incorrect grouping pairs");
                            return;
                        }
                    }
                }
            }
            // If the stack is empty, all symbols matched correctly
            if (stack.isEmpty()) {
                System.out.println("Correct grouping pairs");
            } else {
                System.out.println("Incorrect grouping pairs");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + args[0]);
        } finally {
            if (input != null) {
                input.close();
            }
        }
    }

    // Check if opening and closing symbols match
    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
