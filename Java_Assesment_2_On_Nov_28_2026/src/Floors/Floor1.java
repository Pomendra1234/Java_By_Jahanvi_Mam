package Floors;
public class Floor1 implements Floor{
    static int floorno=1;
    static int slots=20;

    @Override
    public String name() {
        return Thread.currentThread().getName();
    }


    @Override
    public int getFloorno() {
        return floorno;
    }

    @Override
    public void setSlots(int slots) {
        Floor1.slots=slots;
    }

    @Override
    public int getSlots() {
        return slots;
    }
}
