
import Vehicle.Vehicles;
import java.util.Scanner;

// Encapsulation 
// Inheritance 
// Abstraction 
// Polymorphism 
// Collections Framework 
// HashMap and ArrayList 
// Custom Exceptions 
// Date and Time API 
// Multithreading



public class App {
    public static void main(String[] args) throws Exception {
        // 1. Register a vehicle using its registration number.
        //  2. Support three vehicle types: Bike, Car, and SUV.
        int registrationNo=0;
        String vehicleType="";
        try(Scanner sc=new Scanner(System.in);) {
        System.out.println("Registration of vehicle in a Vehicle department.");
        System.out.println("Enter the Registration Number in the form of 9 digit");
        registrationNo=sc.nextInt();
        System.out.println("Enter the Vehicle Type must be car,bike or suv");
        vehicleType=sc.next();
        Vehicles v1=new Vehicles(registrationNo, vehicleType);

        } catch (Exception e) {
        }
        


    }
}
