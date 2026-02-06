import java.util.Scanner;
import java.util.Stack;

// Project 1: Stack Application
// Directions: Create a program to evaluate a math expression using the algorithm
// explained in the slides. Bare minimum: Must be able to handle integers and basic operands.
// Input a string of math expression, output the result.
// ex alg:
    // Value: push onto the value stack.
    // Operator: push onto the operator stack.
    // Left parenthesis: ignore.
    // Right parenthesis: pop operator and two values; push the result of applying that operator
    // to those values onto the operand stack
// Extra Credit: Handle operands that are integers with multiple digits or floats,
// will not crash on illegal input and will give instructions to users.

// Input must be fully parenthesized -> don't need operator precedence
// ex. ((4*3) + (6/2))

public class StackProject1 {
    public static void main(String[] args){

        Scanner keyboard = new Scanner(System.in);
        boolean validInput = false;

        while (!validInput) {

            System.out.println("Please input a fully parenthesized mathematical expression to be computed.");
            System.out.println("Example: ((4*3) + (6/2))");
            System.out.print("Input Expression: ");
            String expression = keyboard.nextLine();

            Stack<Double> value = new Stack<Double>();        // stack to store operands
            Stack<Character> operator = new Stack<Character>(); // stack to store operators
            
            // Will not crash on illegal input +1
            try {
                // reading a char at a time from left to right of the expression
                for (int i = 0; i < expression.length(); i++) {

                    char c = expression.charAt(i);
                    // skip spaces
                    if (c == ' ') continue;

                    // sliding!!
                    if (c == '(') {
                        // ignore left parenthesis
                    }

                    // multi-digit integers and floats +2
                    else if (Character.isDigit(c) || c == '.') {
                        StringBuilder digits = new StringBuilder();
                        while (i < expression.length() &&
                              (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                            digits.append(expression.charAt(i));
                            i++;
                        }
                        i--; // go back to original increment
                        value.push(Double.parseDouble(digits.toString()));
                    }

                    // operators
                    else if (c == '+' || c == '-' || c == '*' || c == '/') {
                        operator.push(c);
                    }

                    // right parenthesis: pop operator and last two values
                    else if (c == ')') {
                        char op1 = operator.pop();
                        double value1 = value.pop(); // right operand
                        double value2 = value.pop(); // left operand

                        // division by zero check
                        if (op1 == '/' && value1 == 0) {
                            throw new ArithmeticException("Division by zero");
                        }

                        double result = 0;
                        if (op1 == '+') result = value2 + value1;
                        if (op1 == '-') result = value2 - value1;
                        if (op1 == '*') result = value2 * value1;
                        if (op1 == '/') result = value2 / value1;

                        value.push(result);
                    }

                    // illegal character
                    else {
                        throw new IllegalArgumentException("Invalid character");
                    }
                }

                // final validation and output
                if (value.size() == 1 && operator.isEmpty()) {
                    System.out.println("Result of expression: " + value.peek());
                    validInput = true; // exit retry loop
                } else {
                    System.out.println("Illegal expression. Please check your parentheses and operators.");
                }
            }
            catch (ArithmeticException e) {
                System.out.println("Error: Division by zero is not allowed.");
            }
            catch (Exception e) {
                System.out.println("Illegal expression. Please enter a valid, fully parenthesized expression.");
            }

            System.out.println(); // blank line before retry
        }
    }
}
