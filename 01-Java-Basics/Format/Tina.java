public class Tina{
    public static void main(String[] args){
        String mountainName = "Mount Apo";
        int heightMeters = 2954;
        double heightFeet = heightMeters * 3.28084;
        
        System.out.printf("Mountain: %s%n", mountainName);
        System.out.printf("Height: %d meters%n", heightMeters);
        System.out.printf("Height in feet: %.2f%n", heightFeet);
    }
}