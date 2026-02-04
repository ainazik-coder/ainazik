import java.util.ArrayList;
public class pr12 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Ainazik");
        names.add("Samat");
        names.add("Aisha");
        names.add("Begim");
        names.removeIf(name -> name.length() % 2 == 0);
        System.out.println(names);
    }
}