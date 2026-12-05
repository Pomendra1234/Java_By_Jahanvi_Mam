import java.util.ArrayList;

public class practice {
    public static void main(String[] args) {
       ArrayList<Integer> slots=new ArrayList<>();
        for(int i=1;i<=20;i++){
        slots.add(i);
       }
       slots.remove(slots.size()-1);
       slots.add(0, 20);
       for(int i=0;i<slots.size();i++){
        System.out.println(slots.get(i));
       }
    }
}
