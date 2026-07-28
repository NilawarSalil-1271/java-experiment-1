import java.util.Scanner;

class ReplaceChar
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        char arr[] = str.toCharArray();

        System.out.print("Enter Index: ");
        int index = sc.nextInt();

        System.out.print("Enter New Character: ");
        char ch = sc.next().charAt(0);

        arr[index] = ch;

        System.out.println("New String = " + String.valueOf(arr));
    }
}