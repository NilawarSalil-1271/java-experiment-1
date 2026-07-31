import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second number: ");
        String s2 = sc.nextLine();

        Integer num1 = Integer.valueOf(s1);
        Integer num2 = Integer.valueOf(s2);

        // Perform operations
        System.out.println("Addition = " + (num1 + num2));
        System.out.println("Subtraction = " + (num1 - num2));
        System.out.println("Multiplication = " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division = " + (num1 / num2));
        } else {
            System.out.println("Division by zero is not possible.");
        }

        sc.close();
    }
}