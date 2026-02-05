import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0.0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;
        double grade;

        // For-loop to read 10 grades
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter grade #" + i + ": ");
            grade = input.nextDouble();

            // Add to total
            total += grade;

            // Update max and min
            if (grade > max) {
                max = grade;
            }
            if (grade < min) {
                min = grade;
            }
        }

        // Calculate average
        double average = total / 10;

        // Print results
        System.out.println("\nGrade Statistics:");
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

        input.close(); // close Scanner
    }
}
