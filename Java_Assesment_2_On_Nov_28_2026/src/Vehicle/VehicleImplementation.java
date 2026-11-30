package Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VehicleImplementation implements VehicleDAO{

    @Override
    public void add(Vehicles v, Connection con) throws SQLException {
        try {
        PreparedStatement ps=con.prepareStatement("insert into vehicle values(?,?);");
        ps.setInt(1, v.getRegistrationNo());
        ps.setString(2, v.getVehicleType());
        System.out.println(String.format("%s row's affected", ps.executeUpdate()));

        }catch(Exception e){
            con.rollback();
            System.out.println(e.getMessage());
        }
        

    }

    @Override
    public Vehicles get(int registrationNo, Connection con) throws SQLException {
        Vehicles vehicle=new Vehicles();
        try {
        Statement ps=con.createStatement();
        ResultSet rs=ps.executeQuery(String.format("select * from vehicle where registrationNo=%d;", registrationNo));
        if (rs.next()) { 
            vehicle.setRegistrationNo(rs.getInt(1));
            vehicle.setVehicleType(rs.getString(2));
            return vehicle;
        }else{
            String s=String.format("%d is not present in a database", registrationNo);
            System.out.println(s);
        }
        } catch (Exception e) {
            con.rollback();
            System.out.println(e.getMessage());
        }
       return null;
    }

    @Override
    public List<Vehicles> getAll(Connection con) throws SQLException {
        List<Vehicles> vehicles=new ArrayList<>();
        try {
        Statement ps=con.createStatement();
        ResultSet rs=ps.executeQuery("select * from vehicle");
        while (rs.next()) { 
            Vehicles v=new Vehicles(rs.getInt(1),rs.getString(2));
            vehicles.add(v);
        }
        } catch (Exception e) {
            con.rollback();
            System.out.println(e.getMessage());
        }
       return vehicles;
    }

    @Override
    public void update(int registrationNo, Connection con) {
        
    }

    @Override
    public void delete(int registrationNo, Connection con) {
    
    }
    
}
