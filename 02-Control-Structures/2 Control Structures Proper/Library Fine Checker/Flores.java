import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        char type = sc.next().charAt(0);
        int daysOverdue = sc.nextInt();
        
        double ratePerDay;
        if (type == 'R'){
            ratePerDay = 20.00;
        }
        else if (type == 'F'){
            ratePerDay = 10.00;
        }
        else{
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        String status;
        if (fine >= 100.00){
            status = "Suspended";
        } else{
            status = "Allowed";
        }
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.println("Borrowing: " + status);
        
        sc.close();
    }
}