import java.util.Scanner;

public class GradeReport {

    public static void main(String[] args) {
       executeGradeReport(75); // grade execution to test the grade
    }

    //High Level Method definition
    private static void executeGradeReport(double score) {
        //    public static void executeGradeReport(double score) { when we want to use the dynamic process

        // score validation
        if (!validateScore(score)) {
            System.out.println("Invalid score!");
            return; // the code stops running
        }
        // letter grade
        char grade = calculateLetterGrade(score);

        // displaying the letter grade
        displayPerformanceMessage(grade);
    }
        // Helper method for score validation
        public static boolean validateScore(double score) {
            return score >= 0 && score <= 100;
        }

        // Helper for calculateLetterGrade
        public static char calculateLetterGrade(double score) {
            if (score >= 80) return 'A';
            else if (score >= 70) return 'B';
            else if (score >= 60) return 'C';
            else if (score >= 50) return 'D';
            else return 'F';
        }

        // Helper method for displaying performance
        public static void displayPerformanceMessage(char grade) {
            System.out.println("Your grade is: " + grade);
        }
}
