// Encapsulation 
// Inheritance 
// Abstraction 
// Polymorphism 
// Collections Framework 
// HashMap and ArrayList 
// Custom Exceptions 
// Date and Time API 
// Multithreading

import ParkingSlot.ParkingSlots;
import java.io.Console;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        ParkingSlot.ParkingSlots ps=new ParkingSlots(1, 20, 0123454322);
        System.out.println(ps.getParkingfloor());
    }
}
