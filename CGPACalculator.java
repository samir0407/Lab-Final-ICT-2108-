import java.util.Scanner;

public class CGPACalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

 
        System.out.print("Student ID: ");
        String studentID = input.nextLine();

        System.out.print("No. of Courses: ");
        int numCourses = input.nextInt();

        int totalCredits = 0;
        int earnedCredits = 0;
        double totalWeightedGP = 0.0;

        for (int i = 1; i <= numCourses; i++) {
            System.out.println("C" + i + ":");

            System.out.print("  Credit (Max 3): ");
            int credit = input.nextInt();

            System.out.print("  CT (Max 30): ");
            int ct = input.nextInt();

            System.out.print("  AT (Max 10): ");
            int at = input.nextInt();

            System.out.print("  FE (Max 60): ");
            int fe = input.nextInt();

            int totalMarks = ct + at + fe;
            double gp = calculateGP(totalMarks);

            totalCredits += credit;
            earnedCredits += credit; // Assuming pass in all courses
            totalWeightedGP += gp * credit;
        }

        double cgpa = totalWeightedGP / totalCredits;
        String grade = getLetterGrade(cgpa);

        // Final Output
        System.out.println("\nStudent ID: " + studentID);
        System.out.println("Credit Taken: " + totalCredits);
        System.out.println("Credit Earned: " + earnedCredits);
        System.out.printf("CGPA: %.2f\n", cgpa);
        System.out.println("Grade: " + grade);

        input.close();
    }

  
    public static double calculateGP(int marks) {
        if (marks >= 80) return 4.0;
        else if (marks >= 75) return 3.75;
        else if (marks >= 70) return 3.5;
        else if (marks >= 65) return 3.25;
        else if (marks >= 60) return 3.0;
        else if (marks >= 55) return 2.75;
        else if (marks >= 50) return 2.5;
        else if (marks >= 45) return 2.25;
        else if (marks >= 40) return 2.0;
        else return 0.0;
    }

 
    public static String getLetterGrade(double cgpa) {
        if (cgpa == 4.0) return "A+";
        else if (cgpa >= 3.75) return "A";
        else if (cgpa >= 3.5) return "A-";
        else if (cgpa >= 3.25) return "B+";
        else if (cgpa >= 3.0) return "B";
        else if (cgpa >= 2.75) return "B-";
        else if (cgpa >= 2.5) return "C+";
        else if (cgpa >= 2.25) return "C";
        else if (cgpa >= 2.0) return "D";
        else return "F";
    }
}