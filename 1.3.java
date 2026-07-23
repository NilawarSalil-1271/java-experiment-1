import java.util.Scanner;

class GreatestOfThree {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input three numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        // Finding the greatest number
        if (a >= b && a >= c) {
            System.out.println("Greatest number is: " + a);
        }
        else if (b >= a && b >= c) {
            System.out.println("Greatest number is: " + b);
        }
        else {
            System.out.println("Greatest number is: " + c);
        }

        sc.close();
    }
}