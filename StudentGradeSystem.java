import java.util.Scanner;

class Student {

    String name;
    int[] marks = new int[3];
    double average;
    char grade;

    // Method to calculate average
    void calculateAverage() {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        average = sum / 3.0;
    }

    // Method to calculate grade
    void calculateGrade() {
        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 50)
            grade = 'C';
        else
            grade = 'F';
    }

    // Method to display report
    void displayReport() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Student Name: " + name);
        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class StudentGradeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        // Input student name
        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        // Input marks
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            s.marks[i] = sc.nextInt();
        }

        // Calculate results
        s.calculateAverage();
        s.calculateGrade();

        // Display report
        s.displayReport();

        sc.close();
    }
}