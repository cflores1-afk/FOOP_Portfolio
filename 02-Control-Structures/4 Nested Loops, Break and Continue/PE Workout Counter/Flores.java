import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String exerciseName = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        
        System.out.println("Exercise: " + exerciseName);
        
        for (int i = 1; i <= sets; i++){
            System.out.print("Set " + i + ": ");
            for (int j = 1; j <= reps; j++){
                System.out.print(j);
                if (j < reps){
                    System.out.print(" ");
                }
            }
            System.out.println(); 
        }
        
        int totalReps = sets* reps;
        System.out.println("total Reps: " + totalReps);
        
        sc.close();
    }
}