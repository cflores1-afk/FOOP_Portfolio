import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        Scanner scanner = new Scanner(System.in);
        
        String name = scanner.nextLine();
        double weightKg = scanner.nextDouble();
        double heightCm = scanner.nextDouble();
        
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weightKg);
        System.out.printf("Height: %.2f m%n", heightM);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", normal);
        
        scanner.close();
    }
}