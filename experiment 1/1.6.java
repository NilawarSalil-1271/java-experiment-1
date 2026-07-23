class SumInRange {
    public static void main(String[] args) {

        int start = 1;
        int end = 10;
        int sum = 0;

        // Check if the range is valid using a logical operator
        if (start > 0 && start <= end) {

            for (int i = start; i <= end; i++) {
                sum = sum + i;
            }

            System.out.println("Range: " + start + " to " + end);
            System.out.println("Sum = " + sum);
        }
        else {
            System.out.println("Invalid Range");
        }
    }
}