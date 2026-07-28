import java.util.Scanner;

public class EvenOddLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        int len = str.length();

        System.out.println("Length = " + len);

        if (len % 2 == 0) {
            System.out.println("String length is Even");
        } else {
            System.out.println("String length is Odd");
        }

        sc.close();
    }
}