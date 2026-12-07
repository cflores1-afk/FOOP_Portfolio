import java.util.Scanner;

public class Tina{
    public static void main(String[] args){
        final double WW_WEIGHT = 0.20;
        final double PT_WEIGHT = 0.50;
        final double EXAM_WEIGHT = 0.30;
        final double PASSING_GRADE = 75.0;
        
        Scanner scanner = new Scanner(System.in);
        
        String name = scanner.nextLine();
        double writtenWork = scanner.nextDouble();
        double performanceTask = scanner.nextDouble();
        
        double gradeBeforeExam = (writtenWork * WW_WEIGHT) + (performanceTask * PT_WEIGHT);
        double examScoreNeeded = (PASSING_GRADE - gradeBeforeExam) / EXAM_WEIGHT;
        double highestPossibleGrade = gradeBeforeExam + (100 * EXAM_WEIGHT);
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossibleGrade);
        
        scanner.close();
    }
}