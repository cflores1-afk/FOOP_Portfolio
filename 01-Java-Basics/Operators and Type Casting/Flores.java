public class Flores{
    public static void main(String[] args){
        int totalSeconds = 4000;
        int quiz1 = 85;
        int quiz2 = 90;
        int quiz3 = 78;
        
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        
        System.out.println(totalSeconds + " seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        
        double average = (double) (quiz1 + quiz2 + quiz3) / 3;
        System.out.println("Average of " + quiz1 + ", " + quiz2 + ", " + quiz3 + " = " + average);
        
        boolean isEven = totalSeconds % 2 == 0;
        System.out.println("Is " + totalSeconds + " even? " + isEven);
    }
}