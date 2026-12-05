package Floors;

import java.util.ArrayList;

public class Floor3 implements Floor {
    static int floorno=3;
   static ArrayList<Integer> slots=new ArrayList<>();

    static{
       for(int i=1;i<=20;i++){
        slots.add(i);
       }
        
    }
    @Override
    public void setSlots(int slotss) {
        slots.add(0,slotss);
    }
     @Override
    public int getSlots() {
        return slots.remove(slots.size()-1);
    }

     @Override
    public String name() {
        return Thread.currentThread().getName();
    }
    @Override
    public int getSize() {
      return slots.size();
    }

    @Override
    public int getFloorno() {
        return floorno;
    }
}
