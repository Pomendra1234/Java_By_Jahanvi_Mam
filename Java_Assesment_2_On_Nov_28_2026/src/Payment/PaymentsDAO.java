package Vehicle;

import java.sql.Connection;
import java.util.List;

public interface PaymentsDAO {
    void add(Payments v,Connection con);
    Payments get(int registrationNo,Connection con);
    List<Payments> getAll(Connection con);
    void update(int registrationNo,Connection con);
    void delete(int registrationNo,Connection con);
}   
