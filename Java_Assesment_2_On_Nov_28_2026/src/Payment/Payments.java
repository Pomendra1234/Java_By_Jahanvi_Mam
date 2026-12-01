package Payment;
import Vehicle.Vehicles;


public class Payments extends Vehicles {
    private int registrationNo;
    private int fees;

    public Payments(int fees, int registrationNo) {
        super(registrationNo);
        this.fees = fees;
    }

    public Payments() {
    }

    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Payment{");
        sb.append("registrationNo=").append(registrationNo);
        sb.append(", fees=").append(fees);
        sb.append('}');
        return sb.toString();
    }

}
