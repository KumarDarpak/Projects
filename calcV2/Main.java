import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        calculatorEngine engine = new calculatorEngine();

        System.out.println("Welcome to the AI Calculator!");
        System.out.println("Enter operation (+, -, *, /): ");
        String userOperation = sc.nextLine().trim();

        if (userOperation.equals("+") || userOperation.equals("-") || userOperation.equals("*") || userOperation.equals("/")) {

        } else {
            System.out.println("Invalid operation!");
        }

        try {
            System.out.println("Please enter the first number! ");
            double firstNum = Double.parseDouble(
                sc.nextLine().trim()
            );

            System.out.println("Please enter the second number! ");
            double secondNum = Double.parseDouble(
                sc.nextLine().trim()
            );

            double result = engine.calculate (userOperation, firstNum, secondNum);

            System.out.println("Result: " + result);
        } catch (NumberFormatException e){
            System.out.println("Please enter the valid number!");
        } catch (ArithmeticException e) {
            
        }
    }
}