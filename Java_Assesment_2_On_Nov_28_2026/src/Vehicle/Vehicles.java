package Vehicle;
public class Vehicles {
    private int registrationNo;
    private String vehicleType;
    public Vehicles(int registrationNo, String vehicleType) {
        this.registrationNo = registrationNo;
        this.vehicleType = vehicleType;
    }
    public Vehicles(int registrationNo){
        this.registrationNo = registrationNo;
    }
    public Vehicles(){}
    public int getRegistrationNo() {
        return registrationNo;
    }
    public void setRegistrationNo(int registrationNo) {
        this.registrationNo = registrationNo;
    }
    public String getVehicleType() {
        return vehicleType;
    }
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehicle{");
        sb.append("registrationNo=").append(registrationNo);
        sb.append(", vehicleType=").append(vehicleType);
        sb.append('}');
        return sb.toString();
    }
    
}
