import java.util.Scanner;

public class JeepneyFare{
    
    public static double getBaseFare(double km) {
        if (km <= 4) {
            return 13.00;
        } else {
            return 13.00 + (km - 4) * 1.80;
        }
    }
    
    public static double getDiscountedFare(double baseFare, char type) {
        if (type == 'S' || type == 'C' || type == 'P') {
            return baseFare * 0.80;
        } else {
            return baseFare;
        }
    }
    
    public static String getTypeName(char type) {
        switch (type) {
            case 'S':
                return "Student";
            case 'C':
                return "Senior Citizen";
            case 'P':
                return "PWD";
            default:
                return "Regular";
        }
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int passengers;
        double km, baseFare, fare;
        double totalFare = 0;
        char type;
        
        passengers = input.nextInt();
        
        for (int i = 1; i <= passengers; i++) {
            
            type = input.next().charAt(0);
            km = input.nextDouble();
            
            baseFare = getBaseFare(km);
            fare = getDiscountedFare(baseFare, type);
            
            totalFare += fare;
            
            System.out.printf("Passenger %d: %s, %.1f km, P%.2f%n", i, getTypeName(type), km, fare);
            
        }
        
        System.out.printf("Total Fare: P%.2f%n", totalFare);
        
    }
}