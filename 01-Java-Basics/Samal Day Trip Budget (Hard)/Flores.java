import java.util.Scanner;
    public class Flores{
        public static void main(String[] agrs){
            final double BOAT_FARE_ONE_WAY = 30.00;
            final double ENTRANCE_FEE_PER_PERSON = 150.00;
            final double COTTAGE_COST = 1500.00;
            
            Scanner sc = new Scanner(System.in);
            
            String leader = sc.nextLine().trim();
            int people = sc.nextInt();
            int travelMinutes = sc.nextInt();
            double budgetPerPerson = sc.nextDouble();
            
            double boatFare = BOAT_FARE_ONE_WAY * 2 * people;
            double entranceFee = ENTRANCE_FEE_PER_PERSON * people;
            double total = boatFare + entranceFee + COTTAGE_COST;
            double costPerPerson = total / people;
            
            int hours = travelMinutes / 60;
            int minutes = travelMinutes % 60;
            
            boolean withinBudget = costPerPerson <= budgetPerPerson;
            
            System.out.printf("Day Trip to \"Island Garden City of Samal\"%n");
            System.out.printf("Leader: %s%n", leader);
            System.out.printf("Group Size: %d%n", people);
            System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
            System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFare);
            System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceFee);
            System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE_COST);
            System.out.printf("%-14s%12.2f%n", "Total", total);
            System.out.printf("%-14s%12.2f%n", "Per Person", costPerPerson);
            System.out.printf("Travel Time: %d hr %d min%n", hours, minutes);
            System.out.printf("Within Budget: %b%n", withinBudget);
            
            sc.close();
            
        }
    }