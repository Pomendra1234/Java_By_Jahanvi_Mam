package Floors;
public class Floor3 implements Floor {
    static int floorno=3;
    static int slots=20;

     @Override
    public String name() {
        return Thread.currentThread().getName();
    }

    @Override
    public void setSlots(int slots) {
        Floor3.slots=slots;
    }

    @Override
    public int getSlots() {
        return slots;
    }

    @Override
    public int getFloorno() {
        return floorno;
    }
}
