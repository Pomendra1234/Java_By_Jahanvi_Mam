package ParkingSlot;

import java.sql.Connection;
import java.util.List;





public interface ParkingSlotsDAO {
    void add(ParkingSlots v,Connection con) throws Exception;
    void get(int registrationNo,Connection con,ParkingSlots v) throws Exception;
    void getAll(Connection con,List<ParkingSlots> list) throws Exception;
    void update(int registrationNo,Connection con) throws Exception;
    void delete(int registrationNo,Connection con) throws Exception;
}   
