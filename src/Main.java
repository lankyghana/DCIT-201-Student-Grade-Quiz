import java.util.Scanner;
public class Main{
     static void main(String[] args){
        // when we want to take the grade score from the user dynamically instead of hadcoding it
//        Scanner gradeInput = new Scanner(System.in);
//        System.out.print("Enter grade score: ");
//        double score = gradeInput.nextDouble();
//        GradeReport.executeGradeReport(score);

        ClassAverage avg = new ClassAverage();
        double av1 = avg.calculateClassAverage(70.0, 50.0);
        double av2 = avg.calculateClassAverage(60.50, 70.0, 50.0);
        double av3 = avg.calculateClassAverage(new double[]{60, 75, 85});
        System.out.println("The 2 score average is: " + av1);
        System.out.println("The 3 score average is: "+ av2);
        System.out.println("The list score average is: " + av3);
    }
}