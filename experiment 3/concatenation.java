import java.util.Scanner;

class ConcatenateName
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        String full = first + " " + last;

        System.out.println("Full Name = " + full);

        sc.close();
    }
}