import java.util.ArrayList;
public class pr6 {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Football");
        sports.add("Hockey");
        sports.add("Swimming");
        sports.add("Tennis");
        ArrayList<String> check = new ArrayList<>();
        check.add("Football");
        check.add("Tennis");
        boolean result = sports.containsAll(check);
        System.out.println(result);
    }
}