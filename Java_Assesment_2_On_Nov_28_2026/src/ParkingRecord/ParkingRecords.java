package ParkingRecord;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import ParkingSlot.ParkingSlots;



/*
LocalDateTime l=LocalDateTime.now();
DateTimeFormatter dtf=DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss");
String result=l.format(dtf);
System.out.println(result);
 */

public class ParkingRecords extends ParkingSlots {
   private String datebefore;
   private String dateafter;
   private int parkingfloor;
    private int parkinglotno;
    private int registrationNo;

    public ParkingRecords(int parkinglotno, int parkingfloor,  int registrationNo, String datebefore,String dateafter) {
        super(parkinglotno,parkingfloor,registrationNo);
        this.dateafter = dateafter;
        this.datebefore = datebefore;
    }

    public ParkingRecords() {
    }
    public String getDatebefore() {
        return datebefore;
    }
    public void setDatebefore(String datebefore) {
        this.datebefore = datebefore;
    }
    public String getDateafter() {
        return dateafter;
    }
    public void setDateafter(String dateafter) {
        this.dateafter = dateafter;
    }
    public void setDateafter(LocalDateTime l){
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss");
        String result=l.format(dtf);
        this.dateafter=result;
    }
    public void setDatebefore(LocalDateTime l){
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss");
        String result=l.format(dtf);
        this.datebefore=result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParkingRecord{");
        sb.append("datebefore=").append(datebefore);
        sb.append(", dateafter=").append(dateafter);
        sb.append(", parkingfloor=").append(parkingfloor);
        sb.append(", parkinglotno=").append(parkinglotno);
        sb.append(", registrationNo=").append(registrationNo);
        sb.append('}');
        return sb.toString();
    }

    
}