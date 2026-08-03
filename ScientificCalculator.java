import java.util.Scanner;

public class ScientificCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========== SCIENTIFIC CALCULATOR ==========");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Square Root");
            System.out.println("8. Sin");
            System.out.println("9. Cos");
            System.out.println("10. Tan");
            System.out.println("11. Log (base 10)");
            System.out.println("12. Natural Log (ln)");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            double num1, num2;

            switch (choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Answer = " + (num1 + num2));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Answer = " + (num1 - num2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Answer = " + (num1 * num2));
                    break;

                case 4:
                    System.out.print("Enter numerator: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter denominator: ");
                    num2 = sc.nextDouble();

                    if (num2 != 0)
                        System.out.println("Answer = " + (num1 / num2));
                    else
                        System.out.println("Division by zero is not allowed.");
                    break;

                case 5:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Answer = " + (num1 % num2));
                    break;

                case 6:
                    System.out.print("Enter base: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    num2 = sc.nextDouble();
                    System.out.println("Answer = " + Math.pow(num1, num2));
                    break;

                case 7:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();

                    if (num1 >= 0)
                        System.out.println("Answer = " + Math.sqrt(num1));
                    else
                        System.out.println("Square root of negative number is not possible.");
                    break;

                case 8:
                    System.out.print("Enter angle (degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("sin(" + num1 + ") = " + Math.sin(Math.toRadians(num1)));
                    break;

                case 9:
                    System.out.print("Enter angle (degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("cos(" + num1 + ") = " + Math.cos(Math.toRadians(num1)));
                    break;

                case 10:
                    System.out.print("Enter angle (degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("tan(" + num1 + ") = " + Math.tan(Math.toRadians(num1)));
                    break;

                case 11:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();

                    if (num1 > 0)
                        System.out.println("log(" + num1 + ") = " + Math.log10(num1));
                    else
                        System.out.println("Log is defined only for positive numbers.");
                    break;

                case 12:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();

                    if (num1 > 0)
                        System.out.println("ln(" + num1 + ") = " + Math.log(num1));
                    else
                        System.out.println("Natural log is defined only for positive numbers.");
                    break;

                case 13:
                    System.out.println("Thank you for using the calculator!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 13);

        sc.close();
    }
}