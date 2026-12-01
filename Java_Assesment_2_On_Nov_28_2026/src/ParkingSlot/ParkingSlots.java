package ParkingSlot;
import Vehicle.Vehicles;

public class ParkingSlots extends Vehicles {
    private int parkingfloor;
    private int parkinglotno;
    private int registrationNo;
    public ParkingSlots(int parkinglotno, int parkingfloor, int registrationNo) {
        super(registrationNo);
        this.parkingfloor = parkingfloor;
        this.parkinglotno = parkinglotno;
    }

    public ParkingSlots() {
    }
    public int getParkingfloor() {
        return parkingfloor;
    }
    public void setParkingfloor(int parkingfloor) {
        this.parkingfloor = parkingfloor;
    }
    public int getParkinglotno() {
        return parkinglotno;
    }
    public void setParkinglotno(int parkinglotno) {
        this.parkinglotno = parkinglotno;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParkingSlot{");
        sb.append("parkingfloor=").append(parkingfloor);
        sb.append(", parkinglotno=").append(parkinglotno);
        sb.append(", registrationNo=").append(registrationNo);
        sb.append('}');
        return sb.toString();
    }
    
}
