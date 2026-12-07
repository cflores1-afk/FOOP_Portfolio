import java.util.Scanner;

public class Flores{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input?");
        int numGrades = sc.nextInt();
        
        int passCount = 0;
        int failCount = 0;
        
        for (int i = 1; i <= numGrades; i++){
            System.out.print("Enter Grade " + i + ": ");
            double grade = sc.nextDouble();
            
            if (grade >= 75){
                passCount++;
            } else{
                failCount++;
            }
        }
        
        System.out.println("\nResults:");
        System.out.println("Pass: " + passCount);
        System.out.println("Fail: " + failCount);
        
        sc.close();
    }
}