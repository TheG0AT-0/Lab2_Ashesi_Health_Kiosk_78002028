import java.util.*;

public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        System.out.println("  Welcome To The Health Kiosk!! "); //Welcome Message.
        System.out.println("--------------------------------");

        //Task 1
        System.out.print("Please Enter a Service Code (P/L/T/C): ");
        char serviceCode = input.next().charAt(0);
        serviceCode = Character.toUpperCase(serviceCode); //Converting input to upper case.

        switch (serviceCode) {
            case 'P': System.out.println("Go To: Pharmacy Desk.");break;
            case 'L': System.out.println("Go To: Lab Desk.");break;
            case 'T': System.out.println("Go To: Triage Desk.");break;
            case 'C': System.out.println("Go To: Counselling Desk.");break;
            default: System.out.println("Invalid Service Code");return;
        }
        System.out.println();

        //Task 2
        double roundedBmi = 0;
        if (serviceCode == 'T') {
            System.out.println("Enter the Health Metric: ");
            System.out.println("Enter 1 for BMI");
            System.out.println("Enter 2 for Dosage round-up");
            System.out.println("Enter 3 for Trig helper");
            int metric = input.nextInt();

            if (metric == 1) {
                System.out.print("Enter weight(kg): ");
                double weight = input.nextDouble();
                System.out.print("Enter height (m): ");
                double height = input.nextDouble();
                double bmi = weight / (height * height); //Calculating the BMI
                roundedBmi = Math.round(bmi * 10) / 10.0; //BMI rounded to one decimal place.

                String category;
                if (roundedBmi < 18.5) {
                    category = "Underweight";
                }
                else if (roundedBmi >= 18.5 && roundedBmi <= 24.9) {
                    category = "Normal";
                }
                else if (roundedBmi >= 25.0 && roundedBmi <= 29.9) {
                    category = "Overweight";
                }
                else {
                    category = "Obese";
                }

                System.out.println("BMI: " + roundedBmi + "  Category: " +  category);
            }
            else if (metric == 2) {
                System.out.print("Enter required dosage(mg): ");
                double dosage = input.nextDouble();

                int tablets = (int)Math.ceil(dosage / 250.0);
                System.out.println("Number of tablets: " + tablets);
            }
            else if  (metric == 3) {
                System.out.print("Enter angle in degrees: ");
                double angle = input.nextDouble();

                double radians = Math.toRadians(angle);
                double sinOfAngle = Math.round(Math.sin(radians) * 1000) / 1000.0;
                double cosOfAngle = Math.round(Math.cos(radians) * 1000) / 1000.0;
                System.out.println("sin of " + angle + " is " + sinOfAngle);
                System.out.println("cos of " + angle + " is " + cosOfAngle);
            }
        }

        //Task 3
        char randomCharacter = (char)('A' + random.nextInt(26));
        String id = String.valueOf(randomCharacter);

        int firstNumber = random.nextInt(7) + 3;
        int secondNumber = random.nextInt(7) + 3;
        int thirdNumber = random.nextInt(7) + 3;
        int fourthNumber = random.nextInt(7) + 3;
        id = id + firstNumber + secondNumber + thirdNumber + fourthNumber;

        if (id.length() != 5) {
            System.out.println("Invalid ID.");
        }
        else if (!Character.isLetter(id.charAt(0))) {
            System.out.println("Invalid ID. First character must be a letter.");
        }
        else if (!Character.isDigit(id.charAt(1)) || !Character.isDigit(id.charAt(2)) || !Character.isDigit(id.charAt(3)) || !Character.isDigit(id.charAt(4))) {
            System.out.println("Invalid ID. Last 4 Characters must be a number.");
        }
        else {
            System.out.println("ID: " + id + "  (ID OK)");
        }

        //Task 4
        System.out.print("Enter your first name: ");
        String firstName = input.next();

        char firstLetter= Character.toUpperCase(firstName.charAt(0));
        char shiftedLetter = (char)('A' + (firstLetter - 'A' + 2) % 26);
        String lastTwoNumbers = id.substring(id.length() - 2);
        int roundedBmiMetric = (int)Math.round(roundedBmi);
        String displayCode = shiftedLetter + lastTwoNumbers + "-" + roundedBmiMetric;
        System.out.println("Display Code: " + displayCode);

        //Task 5
        switch (serviceCode) {
            case 'P': System.out.println("Summary: PHARMACY | ID = " + id + " | Code = " + displayCode);break;

            case 'T': System.out.println("Summary: TRIAGE | ID = " + id + " | BMI = " + roundedBmi + " | Code = " + displayCode);break;

            case 'L': System.out.println("Summary: LAB | ID = " + id + " | Code = " + displayCode);break;

            case 'C': System.out.println("Summary: COUNSELLING | ID = " + id + " | Code = " + displayCode);break;
        }

    }
}
