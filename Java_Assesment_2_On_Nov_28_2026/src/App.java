
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;

import Floors.Floor;
import Floors.Floor1;
import Floors.Floor2;
import Floors.Floor3;
import ParkingRecord.ParkingRecordImplementation;
import ParkingRecord.ParkingRecords;
import ParkingSlot.ParkingSlots;
import ParkingSlot.ParkingSlotsImplementation;
import Payment.PaymentImplementation;
import Payment.Payments;
import Vehicle.VehicleException;
import Vehicle.VehicleImplementation;
import Vehicle.Vehicles;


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

    public static void vehicleExit(Scanner sc, Connection con,PaymentImplementation paymentImplementation)
        throws Exception {

    System.out.println("Enter Registration Number:");
    int registrationNo = sc.nextInt();
    String vehicleType=null;

    try(PreparedStatement ps=con.prepareStatement("select vehicleType from vehicle where registration_No=?")) {
        ps.setInt(1,registrationNo);
        boolean check=ps.execute();
        if(check){
            ResultSet rs=ps.getResultSet();
            while (rs.next()) { 
                vehicleType=rs.getString(1);
            }
        }
    }

    try (PreparedStatement ps = con.prepareStatement("Select * from parkingrecord where registrationNo=?") ) {

        ps.setInt(1, registrationNo);

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new VehicleException("Vehicle is not parked.");
            }

            
            int floor = rs.getInt("parkingfloor");
            int slot = rs.getInt("parkinglotno");

            LocalDateTime entryTime =
                rs.getTimestamp("datebefore").toLocalDateTime();

            LocalDateTime exitTime = LocalDateTime.now().plusHours(2);

            int fees = calculateParkingFee(
                vehicleType, entryTime, exitTime
            );

            System.out.println("\n------ PARKING BILL ------");
            System.out.println("Registration No: " + registrationNo);
            System.out.println("VehicleType: "+vehicleType);
            System.out.println("Floor: " + floor);
            System.out.println("Slot: " + slot);
            System.out.println("Entry: " + entryTime);
            System.out.println("Exit: " + exitTime);
            System.out.println("Total Fees: Rs. " + fees);

            System.out.println("Confirm Payment? (Y/N)");
            char choice = sc.next().charAt(0);

            if (choice != 'Y' && choice != 'y') {
                System.out.println("Payment Cancelled.");
                return;
            }

                paymentImplementation.add(new Payments(fees, registrationNo), con);

                ParkingRecordImplementation parkingRecordImplementation=new ParkingRecordImplementation();
                parkingRecordImplementation.updateAfter(registrationNo, con, exitTime,sc);

                PreparedStatement ps1 =null;

                 try{
                            String sql1 = "SELECT parkinglotno,parkingfloor FROM parkingslot WHERE registrationNo=?";
                            ps1 = con.prepareStatement(sql1);
                            ps1.setInt(1, registrationNo);
                            boolean result = ps1.execute();
                            if (result) {
                            ResultSet rs1 = ps1.getResultSet();
                            while (rs1.next()) {
                                    int floorno=rs1.getInt("parkingfloor");
                                    int slotno=rs1.getInt("parkinglotno");
                                    Floor1 f1=new Floor1();
                                    Floor2 f2=new Floor2();
                                    Floor3 f3=new Floor3();
                                    if(f1.getFloorno()==floorno){
                                        f1.setSlots(slotno);
                                    }else if (f2.getFloorno()==floorno) {
                                        f2.setSlots(slotno);
                                    }else{
                                        f3.setSlots(slotno);
                                    }
                                   }
                            }        
                }finally{
                    System.out.println("This finally runs");
                    ps1.close();
                }
                

                // Release parking slot
                try (PreparedStatement deleteSlot =
                        con.prepareStatement(
                            "DELETE FROM ParkingSlot WHERE registrationNo=?")) {

                    deleteSlot.setInt(1, registrationNo);

                    if (deleteSlot.executeUpdate() != 1) {
                        throw new SQLException("Parking slot not released.");
                    }
                }


                System.out.println("Payment Successful!");
                System.out.println("Parking Slot Released Successfully.");

              
        }
    }
}


    public static void searchParkingHistory(
        Scanner sc, Connection con) throws Exception {

    System.out.println("Enter Registration Number:");
    int registrationNo = sc.nextInt();

    String sql =
        "SELECT v.registration_No, v.vehicleType, " +
        "r.parkingfloor, r.parkinglotno, " +
        "r.datebefore, r.dateafter " +
        "FROM Vehicle v " +
        "JOIN ParkingRecord r " +
        "ON v.registration_No=r.registrationNo " +
        "WHERE v.registration_No=?";

    try (PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, registrationNo);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("Registration: " +
                    rs.getInt("registration_No"));

                System.out.println("Vehicle Type: " +
                    rs.getString("vehicleType"));

                System.out.println("Floor: " +
                    rs.getInt("parkingfloor"));

                System.out.println("Slot: " +
                    rs.getInt("parkinglotno"));

                System.out.println("Entry: " +
                    rs.getTimestamp("datebefore"));

                System.out.println("Exit: " +
                    rs.getTimestamp("dateafter"));

            } else {
                System.out.println("No active parking record found.");
            }
        }
    }
}


    public static void displayDailyRevenue(Connection con)
        throws Exception {

    String sql =
        "SELECT COALESCE(SUM(payment),0) AS revenue " +
        "FROM Payment";

    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            System.out.println(
                "Total Revenue: Rs. " + rs.getInt("revenue")
            );
        }
    }
}


    public static void displayParkedVehicles(Connection con)
        throws Exception {

    String sql =
        "select Vehicle.registration_No ,Vehicle.vehicleType,PArkingSlot.parkingfloor,parkingslot.parkinglotno"+
        " from vehicle inner join parkingslot on vehicle.registration_No=parkingslot.registrationNo";

    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        boolean found = false;

        System.out.println("\n------ PARKED VEHICLES ------");

        while (rs.next()) {

            found = true;

            System.out.println(
                "Registration: " + rs.getInt("registration_No") +
                " | Type: " + rs.getString("vehicleType") +
                " | Floor: " + rs.getInt("parkingfloor") +
                " | Slot: " + rs.getInt("parkinglotno")
            );
        }

        if (!found) {
            System.out.println("No vehicles currently parked.");
        }
    }
}


    public static int calculateParkingFee(
        String vehicleType,
        LocalDateTime entryTime,
        LocalDateTime exitTime) {

    long minutes = Duration.between(entryTime, exitTime).toMinutes();

    long hours = Math.max(1, (minutes + 59) / 60);

    int firstHour = 0;
    int additionalHour = 0;

    switch (vehicleType.toLowerCase()) {

        case "bike":
            firstHour = 20;
            additionalHour = 10;
            break;

        case "car":
            firstHour = 40;
            additionalHour = 20;
            break;

        case "suv":
            firstHour = 60;
            additionalHour = 30;
            break;

        default:
            throw new IllegalArgumentException("Invalid Vehicle Type");
    }

    return (int) (firstHour + (hours - 1) * additionalHour);
}

    
    synchronized public static void parkingSlots(Floor f){
        if(register){
        int slots=f.getSize();
                    if (slots>0) {
                            App.slotno=f.getSlots();
                            App.floorno=f.getFloorno();
                            // f.setSlots(slots);
                            register=false;
                            System.out.println(String.format("Floor name :%s slot no : %d ",f.name(),App.slotno));
                            System.out.println("Remaining slots of floor "+f.getFloorno()+" is "+f.getSize());
                        
                        }else{
                            System.out.println(String.format("Floor name :%s is full so there is no slots left to fill. ",f.name()));
                        }

                    }
    }

    public static Connection connectMysql() throws SQLException{
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/smartparkinglotdatabase", "root","1234");
        return con;
    }
    public static void main(String[] args) throws Exception {
        // 1. Register a vehicle using its registration number.
        //  2. Support three vehicle types: Bike, Car, and SUV.
        int registrationNo=0;
        String vehicleType="";

        try(Scanner sc=new Scanner(System.in); Connection con=connectMysql();) {
             con.setAutoCommit(false);
            VehicleImplementation vehicleImplementation=new VehicleImplementation();
            ParkingSlotsImplementation parkingSlotsImplementation=new ParkingSlotsImplementation();
            ParkingRecordImplementation parkingRecordImplementation=new ParkingRecordImplementation();
            Vehicles news=new Vehicles();
            ParkingSlots parkingSlots =new ParkingSlots();
            ParkingRecords parkingRecord=new ParkingRecords();
            PaymentImplementation paymentImplementation=new PaymentImplementation();
           
                                while(true){
                                        System.out.println("Registration of vehicle in a Vehicle department.");
                                    System.out.println("Enter the Registration Number in the form of 9 digit");
                                    registrationNo=sc.nextInt();
                                    System.out.println("Enter the Vehicle Type must be car,bike or suv");
                                    vehicleType=sc.next();
                                    news.setRegistrationNo(registrationNo);
                                    news.setVehicleType(vehicleType);
                                    parkingRecord.setRegistrationNo(registrationNo);
                                            try{
                                               
                                                
                                                Vehicles tester=vehicleImplementation.get(news.getRegistrationNo(),con);
                                                // System.out.println("tester object"+tester);
                                                if(tester!=null){
                                                throw new VehicleException("Your vehicle already exist Don't be smart.");
                                                }else{
                                                    System.out.println(String.format("this registration No %d doesn't exist.",news.getRegistrationNo()));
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
                    parkingRecordImplementation.add(parkingRecord, con);

                    con.commit();
                    boolean operations=true;
                   operation: while(operations){
                    System.out.println("Operations");
                    System.out.println("1.Search parking history using the vehicle registration number.");
                    System.out.println("2. Calculate parking charges when a vehicle exits.");
                    System.out.println("3.Display all currently parked vehicles.");
                    System.out.println("4.Display total daily revenue.");
                    System.out.println("5.Exit.");
                    System.out.println("Choose Any one of them above");
                    int choice=sc.nextInt();
                    switch (choice) {
                        case 1->{
                            searchParkingHistory(sc, con);
                        }
                        case 2->{
                            vehicleExit(sc, con,paymentImplementation);
                        }
                        case 3->{
                            displayParkedVehicles(con);
                        }
                        case 4->{
                            displayTotalDailyRevenue(con);
                        }
                        case 5->{
                            break operation;
                        }
                        default->{
                            System.out.println("invalid choice");
                        }
                    }
                    }
                    con.commit();
                    slotno=0;
                    floorno=0;
                                                    } catch (VehicleException e) {
                                                        // System.out.println("called");
                                                        System.out.println("Message : "+e.getMessage());
                                                        con.rollback();
                                                         
                                                    }catch (SQLException e) {
                                                        con.rollback();
                                                        System.out.println("Message : "+e.getMessage());
                                                        // System.out.println("called");
                                                    }
        }                           
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        

    }

    public static void displayTotalDailyRevenue(Connection con) throws SQLException {
        Statement statement=con.createStatement();
        boolean check=statement.execute("Select sum(payment) as daily_revenue from payment");
        if(check){
            ResultSet resultSet=statement.getResultSet();
            while (resultSet.next()) { 
                System.out.println("Total Daily Revenue is : "+resultSet.getInt("daily_revenue"));
            }
        }
        else{
            System.out.println("Records of Payment is Empty.");
        }
    }
}
