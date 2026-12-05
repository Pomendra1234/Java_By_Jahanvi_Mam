package Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehicleImplementation implements VehicleDAO{

    @Override
    public void add(Vehicles v, Connection con) throws Exception {
        // System.out.println("Entry add method of vehicle");
        try (PreparedStatement ps=con.prepareStatement("insert into Vehicle values(?,?);");) {
            ps.setInt(1, v.getRegistrationNo());
        ps.setString(2, v.getVehicleType());
        ps.execute();
        if(ps.getUpdateCount()==1){
            System.out.println(String.format("%s row's affected", ps.getUpdateCount()));
        }else{
            throw new VehicleException("Duplicate Entry");
        }
        }
    }

    @Override
    public Vehicles get(int registrationNo, Connection con) throws Exception {
        Vehicles v=new Vehicles();
        // System.out.println("vehcles get enter");
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery(String.format("select * from vehicle where registration_No=%d;", registrationNo));
        if (rs.next()) { 
            v.setRegistrationNo(rs.getInt(1));
            v.setVehicleType(rs.getString(2));
            return v;
        }
        
        }
         v=null;
        return v;
       
       
    }

    @Override
    public void getAll(Connection con,List<Vehicles> list) throws Exception {
        list=new ArrayList<>();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery("select * from vehicle");
        while (rs.next()) { 
            Vehicles v=new Vehicles(rs.getInt(1),rs.getString(2));
            list.add(v);
        }
        }
       
    }

    @Override
    public void update(int registrationNo, Connection con) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("update vehicle set vehicleType=? where registration_No=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the vehicle type->");
            ps.setString(1, sc.next());
            System.out.println("Enter the registrationNo");
            ps.setInt(2, sc.nextInt());
            if (ps.executeUpdate()!=1) {
                throw new VehicleException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }
    }

    @Override
    public void delete(int registrationNo, Connection con) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("delete from vehicle where registration_No=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the registrationNo");
            ps.setInt(1, sc.nextInt());
            
            if (ps.executeUpdate()!=1) {
                throw new VehicleException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }
    }
    
}
