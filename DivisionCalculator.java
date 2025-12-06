// name: mohammed Alshaharani and my ID is 445801999
package lab10;

import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class DivisionCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter first number: ");
            int num1 = Integer.parseInt(input.nextLine());
            
            System.out.print("Enter second number: ");
            int num2 = Integer.parseInt(input.nextLine());
            
            // Check for negative numbers
            if (num1 < 0 || num2 < 0) {
                throw new NegativeNumberException("Negative numbers are not allowed.");
            }
            
            int result = divideNumbers(num1, num2);
            System.out.println("Result = " + result);
            
        } catch (ArithmeticException | NumberFormatException | InputMismatchException e) {
            // Multi-catch block
            if (e instanceof ArithmeticException) {
                System.out.println("Error: Cannot divide by zero.");
            } else if (e instanceof NumberFormatException || e instanceof InputMismatchException) {
                System.out.println("Error: Please enter valid integers only.");
            }
        } catch (NegativeNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // Task 4: Finally block with new message
            System.out.println("Thank you for using the calculator!");
        }
        
        input.close();
    }

    // Method that can throw an exception
    public static int divideNumbers(int a, int b) throws ArithmeticException {
        return a / b;
    }
}