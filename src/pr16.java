import java.util.ArrayList;
import java.util.Collections;
public class pr16 {
    public static void main(String[] args) {
        ArrayList<String> days = new ArrayList<>();
        days.add("Mon");
        days.add("Tue");
        days.add("Wed");
        days.add("Thu");
        days.add("Fri");
        Collections.rotate(days, 2);
        System.out.println(days);
    }
}