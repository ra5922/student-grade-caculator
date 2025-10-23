import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("📚 Student Grade Calculator");

        System.out.print("Enter student's name: ");
        String name = sc.nextLine();

        int totalSubjects = 5;
        double[] marks = new double[totalSubjects];
        double total = 0;

        for (int i = 0; i < totalSubjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
            total += marks[i];
        }

        double average = total / totalSubjects;
        char grade;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 60)
            grade = 'C';
        else if (average >= 40)
            grade = 'D';
        else
            grade = 'F';

        System.out.println("\n--- Result ---");
        System.out.println("Student: " + name);
        System.out.println("Total Marks: " + total + "/" + (totalSubjects * 100));
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}