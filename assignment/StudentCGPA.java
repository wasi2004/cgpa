import java.util.Scanner;

public class StudentCGPA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String studentID = input.nextLine();

        System.out.print("Enter number of courses: ");
        int numCourses = input.nextInt();

        double totalCreditTaken = 0, totalGradePoint = 0, creditEarned = 0;

        for (int i = 1; i <= numCourses; i++) {
            System.out.println("\nCourse " + i + ":");

            System.out.print("Credit (Max 3): ");
            double credit = input.nextDouble();

            System.out.print("Class Test (Max 30): ");
            double ct = input.nextDouble();

            System.out.print("Assignment (Max 10): ");
            double at = input.nextDouble();

            System.out.print("Final Exam (Max 60): ");
            double fe = input.nextDouble();

            double totalMarks = ct + at + fe;
            double gradePoint = 0.0;
            String grade = "";

           
            if (totalMarks >= 80) {
                gradePoint = 4.00;
                grade = "A+";
            } else if (totalMarks >= 75) {
                gradePoint = 3.75;
                grade = "A";
            } else if (totalMarks >= 70) {
                gradePoint = 3.50;
                grade = "A-";
            } else if (totalMarks >= 65) {
                gradePoint = 3.25;
                grade = "B+";
            } else if (totalMarks >= 60) {
                gradePoint = 3.00;
                grade = "B";
            } else if (totalMarks >= 55) {
                gradePoint = 2.75;
                grade = "B-";
            } else if (totalMarks >= 50) {
                gradePoint = 2.50;
                grade = "C+";
            } else if (totalMarks >= 45) {
                gradePoint = 2.25;
                grade = "C";
            } else if (totalMarks >= 40) {
                gradePoint = 2.00;
                grade = "D";
            } else {
                gradePoint = 0.00;
                grade = "F";
            }

            totalCreditTaken += credit;
            totalGradePoint += gradePoint * credit;

            if (!grade.equals("F")) {
                creditEarned += credit;
            }

            System.out.println("Total Marks: " + totalMarks);
            System.out.println("Grade: " + grade);
            System.out.println("Grade Point: " + gradePoint);
        }

        double cgpa = totalGradePoint / totalCreditTaken;

        System.out.println("\n---------------------------");
        System.out.println("Student ID: " + studentID);
        System.out.println("Credit Taken: " + totalCreditTaken);
        System.out.println("Credit Earned: " + creditEarned);
        System.out.printf("CGPA: %.2f\n", cgpa);

       
        String finalGrade = "";
        if (cgpa >= 4.00) finalGrade = "A+";
        else if (cgpa >= 3.75) finalGrade = "A";
        else if (cgpa >= 3.50) finalGrade = "A-";
        else if (cgpa >= 3.25) finalGrade = "B+";
        else if (cgpa >= 3.00) finalGrade = "B";
        else if (cgpa >= 2.75) finalGrade = "B-";
        else if (cgpa >= 2.50) finalGrade = "C+";
        else if (cgpa >= 2.25) finalGrade = "C";
        else if (cgpa >= 2.00) finalGrade = "D";
        else finalGrade = "F";

        System.out.println("Grade: " + finalGrade);
        System.out.println("---------------------------");
    }
}
