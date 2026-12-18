import java.util.*;

public class calc {
   

public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Start to perform the calculation");
        String usrCmd = sc.nextLine();
        
        double calcOutpt = 0.0;
        if (usrCmd.equalsIgnoreCase("start")) {
            System.out.println("Welcome to the Calculator!! ");
                while (usrCmd.equalsIgnoreCase("start")) {
                // User command for operation)
                    System.out.println("Enter the operation (+, *, /, -)");
                    String usrOper = sc.next();

                    // if the user has provided the correct input
                    if (usrOper.equalsIgnoreCase("add") || usrOper.equalsIgnoreCase("subtract") || usrOper.equalsIgnoreCase("divide") || usrOper.equalsIgnoreCase("multiply") || usrOper.equalsIgnoreCase("+") || usrOper.equalsIgnoreCase("-") || usrOper.equalsIgnoreCase("*") || usrOper.equalsIgnoreCase("/")) {
                        System.out.println("Please enter your first Input");

                    double usrInp1 = 0.0, usrInp2 = 0.0;
                    try{
                        usrInp1 = sc.nextDouble();
                    } catch (InputMismatchException e){
                        System.out.println("Please enter a valid number! ");
                        return;
                    }
                    // double usrInp1 = sc.nextDouble();

                    System.out.print("Please enter your second input\n");
                    try{
                        usrInp2 = sc.nextDouble();
                    } catch (InputMismatchException e){
                        System.out.println("Please enter a valid number! ");
                        return;
                    }
                    if (usrOper.equals("+") || usrOper.equalsIgnoreCase("add")) {
                        calcOutpt = usrInp1 + usrInp2;
                        System.out.println("The calculated output is : " + calcOutpt);
                    } else if (usrOper.equals("-") || usrOper.equalsIgnoreCase("subtract")) {
                        calcOutpt = usrInp1 - usrInp2;
                        System.out.println("The calculated output is : " + calcOutpt);
                    } else if (usrOper.equals("*") || usrOper.equalsIgnoreCase("multiply")) {
                        calcOutpt = usrInp1 * usrInp2;
                        System.out.println("The calculated output is : " + calcOutpt);
                    } else if (usrOper.equals("/") || usrOper.equalsIgnoreCase("divide")) {
                        if (usrInp2 == 0) {
                            System.out.print("Sorry Can't divide by Zero 😶 \n");
                            continue;
                        } else {
                            calcOutpt = usrInp1 / usrInp2;
                            System.out.println("The calculated output is : " + calcOutpt);
                        }
                    }
                    }
                    else if (usrOper.equalsIgnoreCase("exit")) {
                        System.out.println("User has entered exit");
                        break;
                    } else {
                        System.out.println("User has entered the another operator (+, -, /, *");
                        return;
                    }
                }
        } else {
            System.out.println("Sorry! Please Restart the program and give Start Command to perform the calculations\n");
            return;
            }
        }
    }