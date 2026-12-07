import java.util.Scanner;

public class Flores{
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int[] favoriteNumbers = new int[5];
       
       for (int i = 0; i < favoriteNumbers.length; i++){
           favoriteNumbers[i] = sc.nextInt();
       }
       
       System.out.println("Your favorite numbers are:");
       for (int i = 0; i < favoriteNumbers.length; i++){
           System.out.println("Number " + (i + 1) + ": " + favoriteNumbers[i]);
       }
       
       sc.close();
    }
}