import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String password = "password";

        System.out.print("Enter Password: ");
        String input = sc.nextLine();

        if (password.equals(input)) {
            System.out.println("Correct Password");
        } else {
            System.out.println("Wrong Password");
        }

        sc.close();
    }
}