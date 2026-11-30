package Vehicle;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface VehicleDAO {
    void add(Vehicles v,Connection con) throws SQLException;
    Vehicles get(int registrationNo,Connection con) throws SQLException;
    List<Vehicles> getAll(Connection con) throws SQLException;
    void update(int registrationNo,Connection con);
    void delete(int registrationNo,Connection con);
}   
