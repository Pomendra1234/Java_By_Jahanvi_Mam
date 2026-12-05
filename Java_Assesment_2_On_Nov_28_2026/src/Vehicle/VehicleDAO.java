package Vehicle;

import java.sql.Connection;
import java.util.List;

public interface VehicleDAO {
    void add(Vehicles v,Connection con) throws Exception;
    Vehicles get(int registrationNo,Connection con) throws Exception;
    void getAll(Connection con,List<Vehicles> list) throws Exception;
    void update(int registrationNo,Connection con) throws Exception;
    void delete(int registrationNo,Connection con) throws Exception;
}   
