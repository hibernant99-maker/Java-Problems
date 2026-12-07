import java.util.Scanner;

public class StudentCgpaTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numStudents = 5;
        int numSubjects = 5;

        double[] credits = new double[numSubjects];
        double[] s1 = new double[numSubjects];
        double[] s2 = new double[numSubjects];
        double[] s3 = new double[numSubjects];
        double[] s4 = new double[numSubjects];
        double[] s5 = new double[numSubjects];

        for (int j = 0; j < numSubjects; j++) {
            System.out.print("Enter credits for Subject " + (j + 1) + ": ");
            credits[j] = input.nextDouble();
        }

        System.out.println("Enter grade points for Student 1:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("  Subject " + (j + 1) + " GP: ");
            s1[j] = input.nextDouble();
        }

        System.out.println("Enter grade points for Student 2:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("  Subject " + (j + 1) + " GP: ");
            s2[j] = input.nextDouble();
        }

        System.out.println("Enter grade points for Student 3:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("  Subject " + (j + 1) + " GP: ");
            s3[j] = input.nextDouble();
        }

        System.out.println("Enter grade points for Student 4:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("  Subject " + (j + 1) + " GP: ");
            s4[j] = input.nextDouble();
        }

        System.out.println("Enter grade points for Student 5:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("  Subject " + (j + 1) + " GP: ");
            s5[j] = input.nextDouble();
        }

        double totalCredits = 0.0;
        for (int j = 0; j < numSubjects; j++) {
            totalCredits += credits[j];
        }

        double sum1 = 0.0;
        double sum2 = 0.0;
        double sum3 = 0.0;
        double sum4 = 0.0;
        double sum5 = 0.0;

        for (int j = 0; j < numSubjects; j++) {
            sum1 += s1[j] * credits[j];
            sum2 += s2[j] * credits[j];
            sum3 += s3[j] * credits[j];
            sum4 += s4[j] * credits[j];
            sum5 += s5[j] * credits[j];
        }

        double cgpa1 = 0.0;
        double cgpa2 = 0.0;
        double cgpa3 = 0.0;
        double cgpa4 = 0.0;
        double cgpa5 = 0.0;

        if (totalCredits > 0.0) {
            cgpa1 = sum1 / totalCredits;
            cgpa2 = sum2 / totalCredits;
            cgpa3 = sum3 / totalCredits;
            cgpa4 = sum4 / totalCredits;
            cgpa5 = sum5 / totalCredits;
        }

        System.out.printf("Student 1 CGPA: %.2f%n", cgpa1);
        System.out.printf("Student 2 CGPA: %.2f%n", cgpa2);
        System.out.printf("Student 3 CGPA: %.2f%n", cgpa3);
        System.out.printf("Student 4 CGPA: %.2f%n", cgpa4);
        System.out.printf("Student 5 CGPA: %.2f%n", cgpa5);


    }
}