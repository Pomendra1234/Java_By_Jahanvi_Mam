package ParkingRecord;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;





public interface ParkingRecordsDAO {
    void add(ParkingRecords v,Connection con) throws Exception;
    void get(int registrationNo,Connection con,ParkingRecords v) throws Exception;
    void getAll(Connection con,List<ParkingRecords> list) throws Exception;
    void update(int registrationNo,Connection con,LocalDateTime dateafter) throws Exception;
    void delete(int registrationNo,Connection con) throws Exception;
}   
