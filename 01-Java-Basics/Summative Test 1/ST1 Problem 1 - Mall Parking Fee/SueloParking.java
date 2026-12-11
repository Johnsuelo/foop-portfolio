import java.util.Scanner;

public class SueloParking{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String plateNumber = input.nextLine();
        char vehicleType = input.next().charAt(0);
        int hours = input.nextInt();
        
        String vehicleName;
        double firstRate;
        double additionalRate;
        
        switch (vehicleType) {
            case 'C':
                vehicleName = "Car";
                firstRate = 50.00;
                additionalRate = 20.00;
                break;
            
            case 'M':
                vehicleName = "Motorcycle";
                firstRate = 30.00;
                additionalRate = 10.00;
                break;
                
            default:
                System.out.println("Invalid Vehicle Type");
                return;
        }
        
        double parkingFee;
        
        if (hours <= 3) {
            parkingFee = firstRate;
        } else {
            parkingFee = firstRate + (hours - 3) * additionalRate;
        }
        
        double overnightFee = 0.00;
        
        if (hours > 12) {
            overnightFee = 150.00;
        }
        
        double total = parkingFee + overnightFee;
        
        System.out.println("Plate Number: " + plateNumber);
        System.out.println("Vehicle: " + vehicleName);
        System.out.println("Hours Parked: " + hours);
        System.out.printf("Parking Fee: P%.2f%n", parkingFee);
        System.out.printf("Overnight Fee: P%.2f%n", overnightFee);
        System.out.printf("Total: P%.2f%n", total);
        
        
    }
}