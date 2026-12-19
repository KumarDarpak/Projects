import java.util.Scanner;

class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the BMI Calculator!");
        System.out.println("PLEASE ! select type \"Imperial\" for (lbs/feet) or \"Metric\" for (Kg/Centimeter)");
        String usrSelectedUnit = sc.nextLine().trim();

        // final result
        double calcResult = 0.0;
        if (usrSelectedUnit.equalsIgnoreCase("Imperial")) {
            try {
                System.out.println("Please Enter Your Height in Feet e.g., Your height is 5.4 feet -> 5.4: ");

                // takikng the feet input from the user
                double userInpFeetDoub = sc.nextDouble();

                // user weight
                System.out.println("Please Enter Your Weight in Lbs: ");
                double userInpLbsDoub = sc.nextDouble();

                String inConvertor = "Imperial";
                // Sending the data to function
                calcResult = imperialBmiCalc(userInpFeetDoub, userInpLbsDoub, inConvertor);
                // return calcResult;
                System.out.println(calcResult);

            } catch (NumberFormatException _) {
                System.out.print("Invalid input! Please enter a valid feet number (e.g., 5.2)");
            }
        } else if (usrSelectedUnit.equalsIgnoreCase("metric")) {
            try {
                String inConvertor = "Metric";
                System.out.print("Please Enter Your Height in Centimeter!");
                double userInpCm = sc.nextDouble();

                System.out.print("Please Enter Your Weight in Centimeter!");
                double userInpKg = sc.nextDouble();

                // Sending the data to function
                calcResult = (imperialBmiCalc(userInpCm, userInpKg, inConvertor));
                System.out.print(calcResult);
            } catch (NumberFormatException _) {
                System.out.print("Invalid input! Please enter a valid centimeter number");
            }
            System.out.println("Final calculated Result: " + calcResult);
        }

        /*
         * // double calcualtedBMI = 0.0;
         * // // taking the input conversion from the user
         * // System.out.
         * println("Please select unit (kgm for kg/m) or (lbf for lbs/feet) or (kgcm for kg/cm)"
         * );
         * // String usrSelectedUnit = sc.nextLine().trim();
         * 
         * // // taking the height and weight from the user
         * 
         * // System.out.println("Enter your height");
         * // double usrheight = sc.nextDouble();
         * // System.out.println("Enter your weight");
         * // double usrWeight = sc.nextDouble();
         * 
         * // switch (usrSelectedUnit) {
         * // case "kgm",
         * // "kg":
         * // calcualtedBMI = usrWeight / (usrheight * usrheight);
         * // break;
         * // case "lbf":
         * // calcualtedBMI = usrWeight / (usrheight * usrheight) * 703;
         * // break;
         * // case "kgcm":
         * // calcualtedBMI = usrWeight / (usrheight * usrheight) * 10_000;
         * // break;
         * // default:
         * // calcualtedBMI = 0.0;
         * // break;
         * // }
         * // System.out.println("Your BMI Index is: " + calcualtedBMI);
         * 
         */
    }

    private static double imperialBmiCalc(double height, double weight, String whichConvertor) {
        double calculatedResult = 0.0;
        if (whichConvertor.equals("Imperial")) {
            int userInpFeetInt = (int) height;
            // getting the decimal value
            double userInpInc = Math.round(height - userInpFeetInt);
            // converting feet into incches
            double totalInches = (userInpFeetInt * 12) + userInpInc;
            calculatedResult = weight / totalInches * totalInches;
        } else if (whichConvertor.equals("Metric")) {
            calculatedResult = (weight / height * height) * 10_000;
        }
        // returning the calc
        return calculatedResult;
    }

    // private static double imperialBmiCalc (double height, double weight) {
    // return height * weight ;
    // }
    // private static double calculateBmiInSiUnit(double w, double h) {
    // return w / (h * h);
    // }

    // private static double CaclculateBmiInM(double w, double h) {
    // return w / (h * h);
    // }

    // private static double CaclculateBmiInCm(double w, double h) {
    // return w / (h * h) * 10000;
    // }

    // private static double calcualtedBmiInLbs(double w, double h) {
    // return w / (h * h) * 703;
    // }
}