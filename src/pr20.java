import java.util.ArrayList;
public class pr20 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        ArrayList<String> it = new ArrayList<>();
        it.add("Sasha");
        it.add("Masha");
        ArrayList<String> hr = new ArrayList<>();
        hr.add("Nikita");
        hr.add("Vladislav");
        departments.add(it);
        departments.add(hr);
        for (ArrayList<String> dep : departments) {
            System.out.println(dep);
        }
    }
}