import java.util.ArrayList;
public class pr9 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Bishkek");
        cities.add("Moscow");
        cities.add("Astana");
        cities.add("Almaty");
        String[] array = cities.toArray(new String[0]);
        for (String city : array) {
            System.out.println(city);
        }
    }
}
