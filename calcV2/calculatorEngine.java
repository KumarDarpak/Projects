public class calculatorEngine {
    public double calculate(String operation, double a, double b) {
        switch (operation.toLowerCase()) {
            case "+":
            case "add":
                return a + b;

            case "-":
            case "subtract":
                return a - b;

            case "multiply":
            case "*":
                return a * b;

            case "divide":
            case "/":
                if (b == 0) {
                    throw new ArithmeticException(
                        "Cannot divide by Zero"
                    );
                }
                return a / b; 
            
            default:
                throw new IllegalArgumentException(
                    "Unsupported operation " + operation
                );
        }
        // return 0.0;
    }
}
