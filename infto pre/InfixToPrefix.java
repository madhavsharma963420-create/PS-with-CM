import java.util.Stack;

public class InfixToPrefix {

    // Function to check operator precedence
    static int precedence(char ch) {
        if (ch == '+' || ch == '-')
            return 1;
        if (ch == '*' || ch == '/')
            return 2;
        if (ch == '^')
            return 3;
        return -1;
    }

    // Function to convert infix to prefix
    static String infixToPrefix(String infix) {

        StringBuilder input = new StringBuilder(infix);
        input.reverse(); // Step 1: Reverse infix

        // Step 2: Replace brackets
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '(')
                input.setCharAt(i, ')');
            else if (input.charAt(i) == ')')
                input.setCharAt(i, '(');
        }

        Stack<Character> stack = new Stack<>();
        String result = "";

        // Step 3: Convert to postfix
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // If operand, add to result
            if (Character.isLetterOrDigit(ch)) {
                result += ch;
            }
            // If '(', push to stack
            else if (ch == '(') {
                stack.push(ch);
            }
            // If ')', pop until '('
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result += stack.pop();
                }
                stack.pop();
            }
            // If operator
            else {
                while (!stack.isEmpty() &&
                        precedence(ch) < precedence(stack.peek())) {
                    result += stack.pop();
                }
                stack.push(ch);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        // Step 4: Reverse result to get prefix
        StringBuilder prefix = new StringBuilder(result);
        return prefix.reverse().toString();
    }

    public static void main(String[] args) {

        String infix = "(A-B/C)*(A/K-L)";
        System.out.println("Infix: " + infix);

        String prefix = infixToPrefix(infix);
        System.out.println("Prefix: " + prefix);
    }
}