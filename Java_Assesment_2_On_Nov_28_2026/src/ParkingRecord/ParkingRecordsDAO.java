package Vehicle;

import java.sql.Connection;
import java.util.List;

public interface ParkingRecordsDAO {
    void add(ParkingRecords v,Connection con);
    ParkingRecords get(int registrationNo,Connection con);
    List<ParkingRecords> getAll(Connection con);
    void update(int registrationNo,Connection con);
    void delete(int registrationNo,Connection con);
}   
