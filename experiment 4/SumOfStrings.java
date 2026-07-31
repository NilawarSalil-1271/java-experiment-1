import java.util.Scanner;

public class SumOfStrings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second number: ");
        String s2 = sc.nextLine();

        Integer num1 = Integer.valueOf(s1);
        Integer num2 = Integer.valueOf(s2);

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);

        sc.close();
    }
}