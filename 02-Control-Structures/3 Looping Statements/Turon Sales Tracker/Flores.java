import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
        final double PRICE = 15.00;
        final int SOLD_OUT = 120;
        
        Scanner sc = new Scanner(System.in);
        
        int days = sc.nextInt();
        
        int totalPieces = 0;
        int soldOutDays = 0;
        for (int day = 1; day <= days; day++){
            int pieces = sc.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalPieces += pieces;
            if (pieces >= SOLD_OUT){
                soldOutDays++;
            }
        }
        
        double sales = totalPieces * PRICE;
        double average = (double) totalPieces / days;
        
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
        
        sc.close();
    }
}