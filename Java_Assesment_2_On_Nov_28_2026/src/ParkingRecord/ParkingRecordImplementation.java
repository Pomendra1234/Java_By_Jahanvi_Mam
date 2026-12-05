package ParkingRecord;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Payment.PaymentException;



public class ParkingRecordImplementation implements ParkingRecordsDAO {

    @Override
    public void add(ParkingRecords v, Connection con) throws Exception {
        // System.out.println("parking record implementation");
        try (PreparedStatement ps=con.prepareStatement("insert into ParkingRecord(parkinglotno,parkingfloor,registrationNo,datebefore) values(?,?,?,?);");) {
            
        ps.setInt(1, v.getParkinglotno());
        ps.setInt(2, v.getParkingfloor());
        ps.setInt(3, v.getRegistrationNo());
        
        LocalDateTime l=LocalDateTime.now();
        ps.setObject(4, l);
        System.out.println(String.format("%s row's affected", ps.executeUpdate()));
        }
    }

    @Override
    public void get(int registrationNo, Connection con, ParkingRecords v) throws Exception {
        v=new ParkingRecords();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery(String.format("select * from ParkingRecord where registrationNo=%d;", registrationNo));
            
        if (rs.next()) { 
            v.setParkinglotno(rs.getInt(1));
            v.setParkingfloor(rs.getInt(2));
            v.setRegistrationNo(rs.getInt(3));
            v.setDatebefore(rs.getTimestamp(4).toLocalDateTime());
            v.setDateafter(rs.getTimestamp(5).toLocalDateTime());
        }else{
            String s=String.format("%d is not present in a database", registrationNo);
            throw new PaymentException(s);
        }

        }catch(PaymentException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void getAll(Connection con, List<ParkingRecords> list) throws Exception {
        list=new ArrayList<>();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery("select * from ParkingRecord");
            
        while (rs.next()) { 
            DateTimeFormatter dtf=DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss");
            String datebefore=rs.getTimestamp(4).toLocalDateTime().format(dtf);
            String dateafter=rs.getTimestamp(5).toLocalDateTime().format(dtf);
            ParkingRecords v=new ParkingRecords(rs.getInt(1),rs.getInt(2),rs.getInt(3),datebefore,dateafter);
            list.add(v);
        }
        }
    }

    @Override
    public void updateAfter(int registrationNo, Connection con,LocalDateTime dateafter,Scanner sc) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("update ParkingRecord set dateafter=? where registrationNo=?;");) {
            System.out.println("Enter the dateafter->");
            ps.setTimestamp(1, Timestamp.valueOf(dateafter));
            System.out.println("Enter the registrationNo");
            ps.setInt(2, registrationNo);

            if (ps.executeUpdate()!=1) {
                throw new ParkingRecordException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }catch(ParkingRecordException e){
            System.out.println(e.getMessage());
            throw new Exception("registrationNo is not present");
        }
        System.out.println("ParkingRecordImplementation updateAfter method used.");
    }

    @Override
    public void delete(int registrationNo, Connection con) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("delete from ParkingRecord where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the registrationNo");
            ps.setInt(1, sc.nextInt());
            
            if (ps.executeUpdate()!=1) {
                throw new ParkingRecordException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }catch(ParkingRecordException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateBefore(int registrationNo, Connection con, LocalDateTime datebefore) throws Exception {
        try(PreparedStatement ps=con.prepareStatement("update ParkingRecord set datebefore=? where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the datebefore->");
            ps.setTimestamp(1, Timestamp.valueOf(datebefore));
            System.out.println("Enter the registrationNo");
            ps.setInt(2, sc.nextInt());

            if (ps.executeUpdate()!=1) {
                throw new ParkingRecordException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }
    }
    
}
