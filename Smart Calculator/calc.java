// import java.util.Scanner;

// public class calc {
//     public static void main(String[] args) {
//         // String s = "Darpak", t = "Kumar";
//         // stringOp(s, t);
//         System.out.println("Welcome to the smart Calculator");
//         System.out.println("Please let me know what arthimetic(+ - / *) you want to proceed with");

//         Scanner sc = new Scanner(System.in);
//         String calcInp = sc.nextLine().trim();
//         // Output the Choosen Arithmetic
//         if (calcInp.equals("+")) {
//             System.out.println("Let's perform the addition");
//         } else if (calcInp.equals("-")) {
//             System.out.println("Let's perform the subtraction");
//         } else if (calcInp.equals("/")) {
//             System.out.println("Let's perform the division");
//         } else if (calcInp.equals("*")) {
//             System.out.println("Let's perform the multiplication");
//         } else {
//             System.out.println("Invalid operator");
//             return;
//         }

//         System.out.print("Please provide the 1st Number \t");
//         String usrNum1 = sc.nextLine();
//         System.out.print("Please provide the 2nd Number \t");
//         String usrNum2 = sc.nextLine();

//         // Creating the Switch conditon
//         try {
//             double num1 = Double.parseDouble(usrNum1.trim());
//             double num2 = Double.parseDouble(usrNum2.trim());
//             double result = 0;

//             switch (calcInp) {
//                 case "+":
//                     result = num1 + num2;
//                     break;
//                 case "*":
//                     result = num1 * num2;
//                     break;
//                 case "-":
//                     result = num1 - num2;
//                     break;
//                 case "/":
//                     if (num2 == 0) {
//                         System.out.println("Error: Cannot divide by zero.");
//                         return;
//                     }
//                     result = num1 / num2;
//                     break;
//                 default:
//                     System.out.println("Please use the correct arithmetic");
//                     return;
//             }
//             if (result == (long) result) {
//                 System.out.println((long) result);
//             } else {
//                 System.out.println(result);
//             }

//         } catch (NumberFormatException e) {
//             System.out.println("Invalid Number Entered");
//         }
//     }

//     private static void stringOp(String val1, String val2) {
//         System.out.println(val1 + " " + val2);
//     }
// };

