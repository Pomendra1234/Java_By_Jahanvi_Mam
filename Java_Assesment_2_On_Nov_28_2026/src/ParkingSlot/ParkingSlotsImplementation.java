package ParkingSlot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ParkingSlotsImplementation implements ParkingSlotsDAO{

    @Override
    public void add(ParkingSlots v, Connection con) throws Exception {
        // System.out.println("Paeking slots enter");
        try (PreparedStatement ps=con.prepareStatement("insert into ParkingSlot values(?,?,?);");) {
            ps.setInt(1, v.getParkingfloor());
        ps.setInt(2, v.getParkinglotno());
        ps.setInt(3, v.getRegistrationNo());
        System.out.println(String.format("%s row's affected", ps.executeUpdate()));
        }
    }

    @Override
    public void get(int registrationNo, Connection con, ParkingSlots v) throws Exception {
         v=new ParkingSlots();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery(String.format("select * from ParkingSlot where registrationNo=%d;", registrationNo));
            
        if (rs.next()) { 
            v.setParkingfloor(rs.getInt(1));
            v.setParkinglotno(rs.getInt(2));
            v.setParkinglotno(rs.getInt(3));
            
        }else{
            String s=String.format("%d is not present in a database", registrationNo);
            throw new ParkingSlotException(s);
        }

        }catch(ParkingSlotException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void getAll(Connection con, List<ParkingSlots> list) throws Exception {
        list=new ArrayList<>();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery("select * from ParkingSlot");
        while (rs.next()) { 
            ParkingSlots v=new ParkingSlots(rs.getInt(1),rs.getInt(2),rs.getInt(2));
            list.add(v);
        }
        }
    }

    @Override
    public void update(int registrationNo, Connection con) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("update ParkingSlot set parkingfloor=?,parkinglotno=? where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the parkingfloor->");
            ps.setInt(1, sc.nextInt());
            System.out.println("Enter the parkinglotno");
            ps.setInt(2, sc.nextInt());
            System.out.println("Enter the registrationNo");
            ps.setInt(3, sc.nextInt());

            if (ps.executeUpdate()!=1) {
                throw new ParkingSlotException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }catch(ParkingSlotException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(int registrationNo, Connection con) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("delete from ParkingSlot where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the registrationNo");
            ps.setInt(1, sc.nextInt());
            
            if (ps.executeUpdate()!=1) {
                throw new ParkingSlotException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }catch(ParkingSlotException e){
            System.out.println(e.getMessage());
        }
    }
    
}
