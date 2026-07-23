class ReverseAndSum {
    public static void main(String[] args) {

        int num = 12345;
        int temp = num;
        int reverse = 0;
        int sum = 0;

        // Reverse the number
        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        // Find the sum of digits
        temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        // Display results
        System.out.println("Original Number = " + num);
        System.out.println("Reversed Number = " + reverse);
        System.out.println("Sum of Digits = " + sum);
    }
}