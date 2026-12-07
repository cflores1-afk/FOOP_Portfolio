import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String item = sc.nextLine();
        double price = Double.parseDouble(sc.nextLine().trim());
        double weekly = Double.parseDouble(sc.nextLine().trim());
        
        double total = 0;
        int weeks = 0;
        
        while (total < price){
            weeks++;
            total+= weekly;
            System.out.printf("Week %d: P%.2f%n", weeks, total);
        }
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", total - price);
        
        sc.close();
    }
}