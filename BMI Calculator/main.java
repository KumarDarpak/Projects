import java.util.Scanner;

class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the BMI Calculator!");
        double calcualtedBMI = 0.0;
        // taking the input conversion from the user
        System.out.println("Please select unit (kgm for kg/m) or (lbf for lbs/feet) or (kgcm for kg/cm)");
        String usrSelectedUnit = sc.nextLine().trim();

        // taking the height and weight from the user

        System.out.println("Enter your height");
        double usrheight = sc.nextDouble();
        System.out.println("Enter your weight");
        double usrWeight = sc.nextDouble();
        /*
         * if (usrSelectedUnit.equalsIgnoreCase("kgm")) {
         * System.out.println("Enter your height in metre");
         * double usrheightInMeter = sc.nextDouble();
         * System.out.println("Enter your weight in Kgs");
         * double usrWeightInKgs = sc.nextDouble();
         * double calcualtedBmiInM = CaclculateBmiInM(usrWeightInKgs, usrheightInMeter);
         * System.out.print(calcualtedBmiInM);
         * } else if (usrSelectedUnit.equals("lbi")) {
         * System.out.println("Enter your height in lbs");
         * double usrHeightInLbs = sc.nextDouble();
         * System.out.println("Enter your weight in ponds");
         * double usrWeightLbs = sc.nextDouble();
         * double calcualtedBmiInLbs = calcualtedBmiInLbs(usrWeightLbs, usrHeightInLbs);
         * System.out.println(calcualtedBmiInLbs);
         * } else if (usrSelectedUnit.equals("kgcm")) {
         * System.out.println("Enter your height in centimeters");
         * double usrHeightInCms = sc.nextDouble();
         * System.out.println("Enter your weight in Kgs");
         * double usrWeightInKg = sc.nextDouble();
         * double calcualtedBmiInCms = CaclculateBmiInCm(usrWeightInKg, usrHeightInCms);
         * System.out.println(calcualtedBmiInCms);
         * }
         */

        switch (usrSelectedUnit) {
            case "kgm":
                calcualtedBMI = usrWeight / (usrheight * usrheight);
                break;
            case "lbf":
                calcualtedBMI = usrWeight / (usrheight * usrheight) * 703;
                break;
            case "kgcm":
                calcualtedBMI = usrWeight / (usrheight * usrheight) * 10_000;
                break;
            default:
                calcualtedBMI = 0.0;
                break;
        }
        System.out.println("Your BMI Index is: " + calcualtedBMI);
    }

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