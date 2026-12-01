package Payment;

import java.sql.Connection;
import java.util.List;



public interface PaymentsDAO {
    void add(Payments v,Connection con) throws Exception;
    void get(int registrationNo,Connection con,Payments v) throws Exception;
    void getAll(Connection con,List<Payments> list) throws Exception;
    void update(int registrationNo,Connection con) throws Exception;
    void delete(int registrationNo,Connection con) throws Exception;
}   
