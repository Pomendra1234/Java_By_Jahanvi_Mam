
import Floors.Floor;
import Floors.Floor1;
import Floors.Floor2;
import Floors.Floor3;
import ParkingRecord.ParkingRecordImplementation;
import ParkingRecord.ParkingRecords;
import ParkingSlot.ParkingSlots;
import ParkingSlot.ParkingSlotsImplementation;
import Vehicle.VehicleException;
import Vehicle.VehicleImplementation;
import Vehicle.Vehicles;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
    static boolean register=true;
    static int slotno=0;
    static int floorno=0;

    synchronized public static void parkingSlots(Floor f){
        if(register){
        int slots=f.getSlots();
                    if (slots>0) {
                            App.slotno=slots--;
                            App.floorno=f.getFloorno();
                            f.setSlots(slots);
                            register=false;
                            System.out.println(String.format("Floor name :%s slot no : %d ",f.name(),f.getSlots()));
                        
                        }else{
                            System.out.println(String.format("Floor name :%s is full so there is no slots left to fill. ",f.name()));
                        }
                    }
    }

    public static Connection connectMysql() throws SQLException{
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/SmartParkingLotDatabase", "root","1234");
        return con;
    }
    public static void main(String[] args) throws Exception {
        // 1. Register a vehicle using its registration number.
        //  2. Support three vehicle types: Bike, Car, and SUV.
        int registrationNo=0;
        String vehicleType="";
        try(Scanner sc=new Scanner(System.in);) {
            VehicleImplementation vehicleImplementation=new VehicleImplementation();
            ParkingSlotsImplementation parkingSlotsImplementation=new ParkingSlotsImplementation();
            ParkingRecordImplementation parkingRecordImplementation=new ParkingRecordImplementation();
            Vehicles news=new Vehicles();
            ParkingSlots parkingSlots =new ParkingSlots();
            ParkingRecords parkingRecord=new ParkingRecords();
                                while(true){
                                    System.out.println("Registration of vehicle in a Vehicle department.");
                                    System.out.println("Enter the Registration Number in the form of 9 digit");
                                    registrationNo=sc.nextInt();
                                    System.out.println("Enter the Vehicle Type must be car,bike or suv");
                                    vehicleType=sc.next();
                                    news.setRegistrationNo(registrationNo);
                                    news.setVehicleType(vehicleType);
                                    parkingRecord.setRegistrationNo(registrationNo);
                                            try (Connection con=connectMysql();){
                                                Vehicles tester=null;
                                                vehicleImplementation.get(news.getRegistrationNo(),con,tester);
                                                if(tester!=null){
                                                throw new VehicleException("Your vehicle already exist Don't be smart.");
                                                }
                                                
                    Thread t1=new Thread(()->{
                        parkingSlots(new Floor1());
                    },"Floor1");
                    Thread t2=new Thread(()->{
                        parkingSlots(new Floor2());
                    },"Floor2");
                    Thread t3=new Thread(()->{
                        parkingSlots(new Floor3());
                    },"Floor3");
                    t1.start();
                    t2.start();
                    t3.start();
                    t1.join();
                    t2.join();
                    t3.join();
                    if (slotno==0&&floorno==0) {
                        throw new VehicleException("Sorry all slots are filled. WAIT TO EMPTY");
                    }
                    register=true;
                    vehicleImplementation.add(news, con);
                    parkingSlots.setParkingfloor(floorno);
                    parkingSlots.setParkinglotno(slotno);
                    parkingSlots.setRegistrationNo(news.getRegistrationNo());
                    parkingSlotsImplementation.add(parkingSlots, con);
                    parkingRecord.setParkingfloor(floorno);
                    parkingRecord.setParkinglotno(slotno);
                    parkingRecord.setDatebefore(LocalDateTime.now().toString());
                    parkingRecordImplementation.updateBefore(news.getRegistrationNo(), con, LocalDateTime.of(LocalDate.now(), LocalTime.now()));


                                                    } catch (VehicleException e) {
                                                        System.out.println("Message : "+e.getMessage());
                                                        continue;
                                                    }catch (SQLException e) {
                                                        System.out.println("Message : "+e.getMessage());
                                                    }
        }
        } catch (Exception e) {
        }
        

    }
}
