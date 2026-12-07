import java.util.Scanner;
    public class Flores{
        public static void main(String[] args){
            final double PRICE_PER_SHIRT = 285.00;
            final int SHIRTS_PER_PACK = 5;
            
            Scanner sc = new Scanner(System.in);
            
            int shirts = sc.nextInt();
            sc.nextLine();
            String buyer = sc.nextLine();
            String size = sc.nextLine();
            double paid = sc.nextDouble();
            
            int fullPacks = shirts / SHIRTS_PER_PACK;
            int looseShirts = shirts % SHIRTS_PER_PACK;
            
            double total = shirts * PRICE_PER_SHIRT;
            double balance = total - paid;
            int percentPaid = (int) (paid / total * 100);
            boolean fullyPaid = paid >= total;
            
            System.out.printf("Buyer: %s%n", buyer);
            System.out.printf("Size: %c%n", size.charAt(0));
            System.out.printf("Shirts: %d%n", shirts);
            System.out.printf("Packs of 5: %d%n", fullPacks);
            System.out.printf("Loose Shirts: %d%n", looseShirts);
            System.out.printf("Total Cost: P%.2f%n", total);
            System.out.printf("Amount Paid: P%.2f%n", paid);
            System.out.printf("Balance: P%.2f%n", balance);
            System.out.printf("Percent Paid: %d%%%n", percentPaid);
            System.out.printf("Fully Paid: %b%n", fullyPaid);
            
            sc.close();
        }
    }