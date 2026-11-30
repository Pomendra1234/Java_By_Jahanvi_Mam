package Vehicle;

import java.sql.Connection;
import java.util.List;

public interface ParkingSlotsDAO {
    void add(ParkingSlots v,,Connection con);
    ParkingSlots get(int registrationNo,Connection con);
    List<ParkingSlots> getAll(Connection con);
    void update(int registrationNo,Connection con);
    void delete(int registrationNo,Connection con);
}   
