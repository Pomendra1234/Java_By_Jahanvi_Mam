package Payment;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PaymentImplementation implements  PaymentsDAO{

    @Override
    public void add(Payments v, Connection con) throws Exception {
        try (PreparedStatement ps=con.prepareStatement("insert into payment values(?,?);");) {
            ps.setInt(1, v.getRegistrationNo());
        ps.setInt(2, v.getFees());
        System.out.println(String.format("%s row's affected", ps.executeUpdate()));
        }
        System.out.println("PaymentImplementation add method runs.");
    }

    @Override
    public void get(int registrationNo, Connection con, Payments v) throws Exception {
         v=new Payments();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery(String.format("select * from payment where registrationNo=%d;", registrationNo));
        if (rs.next()) { 
            v.setRegistrationNo(rs.getInt(1));
            v.setFees(rs.getInt(2));
            
        }else{
            String s=String.format("%d is not present in a database", registrationNo);
            throw new PaymentException(s);
        }

        }catch(PaymentException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void getAll(Connection con, List<Payments> list) throws Exception {
       list=new ArrayList<>();
        try(Statement ps=con.createStatement();) {
            ResultSet rs=ps.executeQuery("select * from payment");
        while (rs.next()) { 
            Payments v=new Payments(rs.getInt(1),rs.getInt(2));
            list.add(v);
        }
        }
    }

    @Override
    public void update(int registrationNo, Connection con) throws Exception {
       try(PreparedStatement ps=con.prepareStatement("update payment set payment=? where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the payment->");
            ps.setInt(1, sc.nextInt());
            System.out.println("Enter the registrationNo");
            ps.setInt(2, sc.nextInt());
            
            if (ps.executeUpdate()!=1) {
                throw new PaymentException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }
    }

    @Override
    public void delete(int registrationNo, Connection con) throws Exception {
       try(PreparedStatement ps=con.prepareStatement("delete from payment where registrationNo=?;");Scanner sc=new Scanner(System.in);) {
            System.out.println("Enter the registrationNo");
            ps.setInt(1, sc.nextInt());
            
            if (ps.executeUpdate()!=1) {
                throw new PaymentException("registrationNo is not present");
            }else{
                System.out.println(ps.executeUpdate()+" row's affected");
            }
        }
    }
}
